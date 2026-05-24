$session = New-Object Microsoft.PowerShell.Commands.WebRequestSession

# 1. Login
Write-Host "Attempting to login as admin..."
$loginBody = @{
    aemail = 'admin@nbfc.com'
    apass  = 'admin'
}
$loginResponse = Invoke-WebRequest -Uri 'http://localhost:8080/checkinfo' -Method Post -Body $loginBody -WebSession $session -UseBasicParsing
if ($loginResponse.Content -match "Dashboard") {
    Write-Host "[SUCCESS] Logged in successfully!"
} else {
    Write-Host "[FAIL] Login failed."
    exit 1
}

# 2. Fetch admin loans page
Write-Host "Fetching initial admin-loans list..."
$loansResponse = Invoke-WebRequest -Uri 'http://localhost:8080/admin-loans' -WebSession $session -UseBasicParsing
$matches = [regex]::matches($loansResponse.Content, '/single-loans/(\d+)')
$lids = @()
foreach ($match in $matches) {
    $lids += [int]$match.Groups[1].Value
}
$uniqueLids = $lids | Sort-Object -Unique
Write-Host "Found unique loan IDs in UI: $uniqueLids"

if ($uniqueLids.Count -eq 0) {
    Write-Host "[FAIL] No loans found to test deletion."
    exit 1
}

$targetLid = $uniqueLids[0]
Write-Host "Deleting loan ID $targetLid..."
$deleteResponse = Invoke-WebRequest -Uri "http://localhost:8080/admin/deleteLoan/$targetLid" -WebSession $session -UseBasicParsing

# 3. Fetch again and verify
Write-Host "Fetching admin-loans list again to verify deletion..."
$loansResponse2 = Invoke-WebRequest -Uri 'http://localhost:8080/admin-loans' -WebSession $session -UseBasicParsing
$matches2 = [regex]::matches($loansResponse2.Content, '/single-loans/(\d+)')
$lids2 = @()
foreach ($match in $matches2) {
    $lids2 += [int]$match.Groups[1].Value
}
$uniqueLids2 = $lids2 | Sort-Object -Unique
Write-Host "Remaining loan IDs in UI: $uniqueLids2"

if ($uniqueLids2 -notcontains $targetLid) {
    Write-Host "[SUCCESS] Loan ID $targetLid has been successfully deleted!"
} else {
    Write-Host "[FAIL] Loan ID $targetLid is still present!"
    exit 1
}

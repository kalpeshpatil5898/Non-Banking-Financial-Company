import requests
import re

def verify():
    session = requests.Session()
    
    # 1. Login
    print("Attempting to login as admin...")
    login_url = "http://localhost:8080/checkinfo"
    payload = {
        "aemail": "admin@nbfc.com",
        "apass": "admin"
    }
    response = session.post(login_url, data=payload, allow_redirects=True)
    if response.status_code == 200 and "Dashboard" in response.text:
        print("[SUCCESS] Logged in successfully!")
    else:
        print(f"[FAIL] Login failed. Status code: {response.status_code}")
        # Print a snippet of the response
        print(response.text[:500])
        return

    # 2. Get Admin Loans page
    print("\nFetching admin-loans page to see the initial loan records...")
    loans_url = "http://localhost:8080/admin-loans"
    response = session.get(loans_url)
    
    # Let's count how many "/single-loans/" references exist (each loan card/row links to /single-loans/{lid})
    loan_ids = re.findall(r'/single-loans/(\d+)', response.text)
    unique_loan_ids = sorted(list(set(int(lid) for lid in loan_ids)))
    print(f"Found {len(unique_loan_ids)} unique loans in the UI: {unique_loan_ids}")
    
    if not unique_loan_ids:
        print("[FAIL] No loans found to test deletion!")
        return

    # Let's select the first loan to delete
    target_lid = unique_loan_ids[0]
    print(f"\nProceeding to delete loan ID: {target_lid} via GET /admin/deleteLoan/{target_lid}...")
    
    delete_url = f"http://localhost:8080/admin/deleteLoan/{target_lid}"
    response = session.get(delete_url, allow_redirects=True)
    
    if response.status_code == 200:
        print(f"[SUCCESS] Delete request returned status 200.")
    else:
        print(f"[FAIL] Delete request failed with status: {response.status_code}")
        return

    # 3. Verify loan is deleted
    print("\nFetching admin-loans page again to verify deletion...")
    response = session.get(loans_url)
    post_loan_ids = re.findall(r'/single-loans/(\d+)', response.text)
    post_unique_loan_ids = sorted(list(set(int(lid) for lid in post_loan_ids)))
    print(f"Loans remaining in the UI: {post_unique_loan_ids}")
    
    if target_lid not in post_unique_loan_ids:
        print(f"[SUCCESS] Loan ID {target_lid} has been successfully deleted!")
    else:
        print(f"[FAIL] Loan ID {target_lid} is still present in the list after deletion!")

if __name__ == "__main__":
    verify()

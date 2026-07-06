from fastapi import FastAPI
from pydantic import BaseModel
import uvicorn
from typing import List, Dict, Any
import time

app = FastAPI()

class ProgramDto(BaseModel):
    id: int
    name: String
    handle: String
    url: String
    bounty_min: float
    bounty_max: float
    platform: String

@app.get("/api/programs")
def get_programs(platform: str = "all", search: str = "", minBounty: float = 0.0):
    # Mock some data
    programs = [
        {
            "id": 1,
            "name": "Google VRP",
            "handle": "google",
            "url": "https://bughunters.google.com",
            "bounty_min": 100.0,
            "bounty_max": 31337.0,
            "platform": "hackerone"
        },
        {
            "id": 2,
            "name": "Tesla",
            "handle": "tesla",
            "url": "https://bugcrowd.com/tesla",
            "bounty_min": 100.0,
            "bounty_max": 15000.0,
            "platform": "bugcrowd"
        },
        {
            "id": 3,
            "name": "Red Bull",
            "handle": "redbull",
            "url": "https://intigriti.com/redbull",
            "bounty_min": 0.0,
            "bounty_max": 5000.0,
            "platform": "intigriti"
        },
        {
            "id": 4,
            "name": "Uber",
            "handle": "uber",
            "url": "https://hackerone.com/uber",
            "bounty_min": 500.0,
            "bounty_max": 50000.0,
            "platform": "hackerone"
        }
    ]
    
    # Filter
    filtered = [
        p for p in programs 
        if (platform == "all" or p["platform"] == platform) 
        and (minBounty == 0.0 or p["bounty_max"] >= minBounty)
        and (search.lower() in p["name"].lower() or search == "")
    ]
    
    return {
        "total": len(filtered),
        "programs": filtered
    }

@app.get("/api/recon/tools/status")
def tools_status():
    return {
        "subfinder": True,
        "httpx": True,
        "nuclei": True,
        "nmap": True
    }

class ReconRequest(BaseModel):
    domain: str
    program_name: str
    scope_confirmed: bool
    run_ai: bool

@app.post("/api/recon/start")
def start_recon(req: ReconRequest):
    time.sleep(1) # Simulate some work
    return {
        "recon": {
            "domain": req.domain,
            "subdomains": [f"api.{req.domain}", f"dev.{req.domain}", f"staging.{req.domain}"],
            "alive_hosts": [
                {"url": f"https://api.{req.domain}", "status_code": 200, "title": "API Gateway", "tech": ["Nginx", "Python"]},
                {"url": f"http://dev.{req.domain}", "status_code": 403, "title": "Forbidden", "tech": ["Apache"]}
            ],
            "open_ports": [
                {"port": "80", "state": "open", "service": "http", "version": "Nginx"},
                {"port": "443", "state": "open", "service": "https", "version": "Nginx"}
            ],
            "vulnerabilities": [
                {
                    "template_id": "cve-2023-1234",
                    "name": "Reflected XSS",
                    "severity": "high",
                    "description": "Cross site scripting found on search endpoint.",
                    "matched_at": f"https://api.{req.domain}/search?q=<script>alert(1)</script>",
                    "cvss_score": 7.5,
                    "cve_id": ["CVE-2023-1234"],
                    "reference": ["https://hackerone.com/reports/12345"]
                }
            ],
            "total_findings": 1,
            "error": None
        },
        "ai_analysis": None
    }

class ReportRequest(BaseModel):
    vulnerability: Dict[str, Any]
    chain_analysis: str
    program_name: str
    domain: str

@app.post("/api/reports/generate")
def generate_report(req: ReportRequest):
    time.sleep(1)
    vuln_name = req.vulnerability.get("name", "Vulnerability")
    
    sections = {
        "Summary": f"A {vuln_name} was discovered on {req.domain} within the {req.program_name} program.",
        "Steps To Reproduce": "1. Navigate to the target domain.\n2. Inject payload.\n3. Observe execution.",
        "Impact": "An attacker could steal user sessions or execute arbitrary code."
    }
    
    full = f"# {vuln_name} on {req.domain}\n\n## Summary\n{sections['Summary']}\n\n## Steps to Reproduce\n{sections['Steps To Reproduce']}\n\n## Impact\n{sections['Impact']}"
    
    return {
        "vulnerability": vuln_name,
        "full_report": full,
        "sections": sections,
        "program": req.program_name,
        "domain": req.domain
    }

if __name__ == "__main__":
    uvicorn.run(app, host="0.0.0.0", port=8000)

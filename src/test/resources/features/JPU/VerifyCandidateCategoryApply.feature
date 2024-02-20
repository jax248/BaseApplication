Feature: Active Web Applies For Category and Sub Category.
  Description: The purpose of this feature is to verify candidate synced to BH on with valid category from Modis CA

  Scenario Outline: <SNo>. Verify that candidate is created for the job apply using Active apply for Category and Sub category.
    Given A 'standard' user is logged into Bullhorn
    When User searches for the web applied employee from 'Modis CA' via Category '<category>' and Subcategory '<subCategory>'
    Then Category name should be defaut as 'VP'

    Examples: 
      | SNo | category                      | subCategory                            |
      |   1 | Accounting / Human Resources  | Accountant - General                   |
      |   2 | Accounting / Human Resources  | Accountant - Financial                 |
      |   3 | Accounting / Human Resources  | Accountant - Tax                       |
      |   4 | Accounting / Human Resources  | Accounts Receivable                    |
      |   5 | Accounting / Human Resources  | Accounts Payable                       |
      |   6 | Accounting / Human Resources  | Analyst                                |
      |   7 | Accounting / Human Resources  | Auditor                                |
      |   8 | Accounting / Human Resources  | Billing                                |
      |   9 | Accounting / Human Resources  | Bookkeeper                             |
      |  10 | Accounting / Human Resources  | Consultant                             |
      |  11 | Accounting / Human Resources  | Controller                             |
      |  12 | Accounting / Human Resources  | HR Manager                             |
      |  13 | Accounting / Human Resources  | HR Recruiter                           |
      |  14 | Accounting / Human Resources  | HR Technical Recruiter                 |
      |  15 | Accounting / Human Resources  | Payroll                                |
      |  16 | Accounting / Human Resources  | HR Systems Analyst                     |
      |  17 | Administrative / Clerical     | Administrative Assistant               |
      |  18 | Administrative / Clerical     | Buyer                                  |
      |  19 | Administrative / Clerical     | Customer Service                       |
      |  20 | Administrative / Clerical     | Legal Assistant                        |
      |  21 | Administrative / Clerical     | Receptionist                           |
      |  22 | Administrative / Clerical     | Secretarial                            |
      |  23 | Administrative / Clerical     | Collections                            |
      |  24 | Administrative / Clerical     | Employee Services                      |
      |  25 | Administrative / Clerical     | Clerical                               |
      |  26 | Administrative / Clerical     | Call Center                            |
      |  27 | Banking / Finance / Insurance | Actuary                                |
      |  28 | Banking / Finance / Insurance | Bank Operations                        |
      |  29 | Banking / Finance / Insurance | Bank Teller                            |
      |  30 | Banking / Finance / Insurance | Banking Sales                          |
      |  31 | Banking / Finance / Insurance | Claims                                 |
      |  32 | Banking / Finance / Insurance | Financial Analyst                      |
      |  33 | Banking / Finance / Insurance | Financial Sales                        |
      |  34 | Banking / Finance / Insurance | Insurance Sales                        |
      |  35 | Banking / Finance / Insurance | Insurance Operations                   |
      |  36 | Banking / Finance / Insurance | Investments                            |
      |  37 | Banking / Finance / Insurance | Loan                                   |
      |  38 | Banking / Finance / Insurance | Stock Broker                           |
      |  39 | Banking / Finance / Insurance | Underwriting                           |
      |  40 | Banking / Finance / Insurance | Product Development                    |
      |  41 | Call Center                   | Call Center                            |
      |  42 | Content/Document Management   | Content                                |
      |  43 | Data Warehouse                | Data Warehouse                         |
      |  44 | Engineering                   | Aerospace                              |
      |  45 | Engineering                   | Agriculture                            |
      |  46 | Engineering                   | Bio-Medical                            |
      |  44 | Engineering                   | Chemical                               |
      |  45 | Engineering                   | Civil                                  |
      |  46 | Engineering                   | Electrical                             |
      |  47 | Engineering                   | Electronic                             |
      |  48 | Engineering                   | Engineering Consulting                 |
      |  49 | Engineering                   | Engineering Management                 |
      |  50 | Engineering                   | Environmental                          |
      |  51 | Engineering                   | Industrial                             |
      |  52 | Engineering                   | Manufacturing                          |
      |  53 | Engineering                   | Marine                                 |
      |  54 | Engineering                   | Mechanical                             |
      |  55 | Engineering                   | Metallurgical                          |
      |  56 | Engineering                   | Mining                                 |
      |  57 | Engineering                   | Nuclear                                |
      |  58 | Engineering                   | Optical                                |
      |  59 | Engineering                   | Packaging                              |
      |  60 | Engineering                   | Petroleum                              |
      |  61 | Engineering                   | Process                                |
      |  62 | Engineering                   | Project                                |
      |  63 | Engineering                   | Quality                                |
      |  64 | Engineering                   | Structural                             |
      |  65 | Entertainment                 | Accounting                             |
      |  66 | Entertainment                 | Animation                              |
      |  67 | Entertainment                 | Casting                                |
      |  68 | Entertainment                 | Creative                               |
      |  69 | Entertainment                 | DVD Production                         |
      |  70 | Entertainment                 | Music                                  |
      |  65 | Entertainment                 | Post Production                        |
      |  66 | Entertainment                 | Production                             |
      |  67 | Entertainment                 | Publicity                              |
      |  68 | Entertainment                 | Research                               |
      |  69 | Entertainment                 | Technology                             |
      |  70 | Entertainment                 | Theatrical and Stage Production        |
      |  71 | General / Other               | Assembly                               |
      |  72 | General / Other               | Construction Worker                    |
      |  73 | General / Other               | Day Laborer                            |
      |  74 | General / Other               | Driver                                 |
      |  75 | General / Other               | Electrician                            |
      |  76 | General / Other               | Entertainment                          |
      |  77 | General / Other               | Groundskeeping                         |
      |  78 | General / Other               | Hotel Staff                            |
      |  79 | General / Other               | Law Enforcement                        |
      |  80 | General / Other               | Mechanic                               |
      |  81 | General / Other               | Protective                             |
      |  82 | General / Other               | Restaurant Staff                       |
      |  83 | General / Other               | Skilled Trades                         |
      |  84 | General / Other               | Travel                                 |
      |  85 | General / Other               | Warehouse                              |
      |  86 | General / Other               | Animal Groomer                         |
      |  87 | General / Other               | Animal Trainer                         |
      |  88 | General / Other               | General Automotive                     |
      |  89 | General / Other               | Aircraft General Business              |
      |  90 | General / Other               | Flight Operations                      |
      |  91 | General / Other               | Warehouse - General Labor              |
      |  92 | General / Other               | Shipping - Receving Clerk              |
      |  93 | General / Other               | Warehouse - Pick                       |
      |  94 | General / Other               | Forklift Driver                        |
      |  95 | General / Other               | Driver - Class A                       |
      |  96 | General / Other               | Driver - Class B                       |
      |  97 | General / Other               | Driver - Non CDL                       |
      |  98 | General / Other               | Manufacturing Production Technician    |
      |  99 | General / Other               | Manufacturing Quality Control          |
      | 100 | General / Other               | Transportation                         |
      | 101 | General / Other               | General Hospitality                    |
      | 102 | General / Other               | Design                                 |
      | 103 | General / Other               | Fashion                                |
      | 104 | General / Other               | Machine Operator                       |
      | 105 | General / Other               | Machinist                              |
      | 106 | Health Care                   | Administration                         |
      | 107 | Health Care                   | Billing                                |
      | 108 | Health Care                   | CNT                                    |
      | 109 | Health Care                   | Dental Assistant                       |
      | 110 | Health Care                   | Dentist                                |
      | 111 | Health Care                   | Nursing                                |
      | 112 | Health Care                   | Optician                               |
      | 113 | Health Care                   | Patient Care                           |
      | 114 | Health Care                   | Pharmacist                             |
      | 115 | Health Care                   | Physician                              |
      | 116 | Health Care                   | Radiation Technologist                 |
      | 117 | Health Care                   | Therapist                              |
      | 118 | Health Care                   | Regulatory                             |
      | 119 | Health Care                   | Pharmaceutical - Clinical              |
      | 120 | Health Care                   | Pharmaceutical Preclinical Development |
      | 121 | Health Care                   | Research                               |
      | 122 | Health Care                   | LPN                                    |
      | 123 | Health Care                   | Medical Practitioner                   |
      | 124 | Health Care                   | CNA                                    |
      | 125 | Information Systems           | Business Analyst                       |
      | 126 | Information Systems           | Consulting                             |
      | 127 | Information Systems           | Database Administrator                 |
      | 128 | Information Systems           | Database Developer                     |
      | 129 | Information Systems           | Graphics                               |
      | 130 | Information Systems           | Hardware Technician                    |
      | 131 | Information Systems           | Hardware Engineer                      |
      | 132 | Information Systems           | Help Desk                              |
      | 133 | Information Systems           | Management                             |
      | 134 | Information Systems           | Network Administrator                  |
      | 135 | Information Systems           | Project Manager                        |
      | 136 | Information Systems           | Quality Assurance                      |
      | 137 | Information Systems           | Security                               |
      | 138 | Information Systems           | Software Engineer                      |
      | 139 | Information Systems           | Systems Administrator                  |
      | 140 | Information Systems           | Systems Analyst                        |
      | 141 | Information Systems           | Technical Writer                       |
      | 142 | Information Systems           | Trainer                                |
      | 143 | Information Systems           | Web Developer                          |
      | 145 | Information Systems           | Configuration Management               |
      | 146 | Information Systems           | Architect - IT                         |
      | 147 | Information Systems           | Engineering Systems                    |
      | 148 | Information Systems           | Mobile Developer                       |
      | 149 | Health Care                   | Dietary                                |
      | 150 | Health Care                   | Executive                              |
      | 151 | Health Care                   | Home Healthcare                        |
      | 152 | Health Care                   | Laboratory                             |
      | 152 | Health Care                   | Medical Technician                     |
      | 155 | Health Care                   | Medical Records                        |
      | 156 | Health Care                   | Mental Health                          |
      | 157 | Legal                         | Telecommunications                     |
      | 158 | Legal                         | Technology                             |
      | 159 | Legal                         | Administrative Law                     |
      | 160 | Legal                         | Open                                   |
      | 161 | Legal                         | Business Law                           |
      | 162 | Legal                         | Estate Planning                        |
      | 163 | Legal                         | Antitrust                              |
      | 164 | Legal                         | Entertainment and Sports               |
      | 165 | Legal                         | International                          |
      | 166 | Legal                         | Immigration                            |
      | 167 | Legal                         | Tax                                    |
      | 168 | Legal                         | Environmental                          |
      | 169 | Legal                         | Labor and Employment                   |
      | 170 | Legal                         | Litigation                             |
      | 171 | Legal                         | Maritime                               |
      | 172 | Legal                         | Real Property                          |
      | 173 | Legal                         | Tort                                   |
      | 174 | Legal                         | Legal Nursing                          |
      | 175 | Legal                         | Appellate Practice                     |
      | 176 | Legal                         | Banking and Commercial Finance         |
      | 177 | Legal                         | Bankruptcy                             |
      | 178 | Legal                         | Contracts                              |
      | 179 | Legal                         | ERISA                                  |
      | 180 | Legal                         | Family                                 |
      | 181 | Legal                         | Government Contracts                   |
      | 182 | Legal                         | Health Care                            |
      | 183 | Legal                         | Insurance                              |
      | 184 | Legal                         | Intellectual Property                  |
      | 185 | Legal                         | Litigation - Civil                     |
      | 186 | Legal                         | Litigatin - Criminal                   |
      | 187 | Legal                         | Military                               |
      | 188 | Legal                         | Municipal Finance                      |
      | 189 | Legal                         | Securities                             |
      | 190 | Legal                         | Trust and Estates                      |
      | 191 | Legal                         | Workers Comp                           |
      | 192 | Legal                         | Corporate Counsel                      |
      | 193 | Management                    | Administration                         |
      | 194 | Management                    | Construction                           |
      | 195 | Management                    | Consultant                             |
      | 196 | Management                    | Finance                                |
      | 197 | Management                    | Laboratory                             |
      | 198 | Management                    | Maintenance                            |
      | 199 | Management                    | Manufacturing                          |
      | 200 | Management                    | Marketing                              |
      | 201 | Management                    | Non-Profit                             |
      | 202 | Management                    | Purchasing                             |
      | 203 | Management                    | R & D                                  |

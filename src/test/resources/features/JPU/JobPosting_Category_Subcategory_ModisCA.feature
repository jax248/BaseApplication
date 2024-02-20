Feature: Job Posting Category and Sub category.
  Description: The purpose of this feature is to test Category and Sub category in BH.

  Scenario Outline: <S.NO> Validate Job gets published for different '<Category>' and '<Subcategory>'
    Given A 'standard' user is logged into Bullhorn
    When User creates a job to Site '<BusinessUnit>' with '<Category>' and '<Subcategory>'
    Then Job should be posted successfully

    Examples: 
      | S.NO | BusinessUnit | Category                      | Subcategory                            |
      |    1 | Modis CA     | Accounting / Human Resources  | Accountant - General                   |
      |    2 | Modis CA     | Accounting / Human Resources  | Accountant - Financial                 |
      |    3 | Modis CA     | Accounting / Human Resources  | Accountant - Tax                       |
      |    4 | Modis CA     | Accounting / Human Resources  | Accounts Receivable                    |
      |    5 | Modis CA     | Accounting / Human Resources  | Accounts Payable                       |
      |    6 | Modis CA     | Accounting / Human Resources  | Analyst                                |
      |    7 | Modis CA     | Accounting / Human Resources  | Auditor                                |
      |    8 | Modis CA     | Accounting / Human Resources  | Billing                                |
      |    9 | Modis CA     | Accounting / Human Resources  | Bookkeeper                             |
      |   10 | Modis CA     | Accounting / Human Resources  | Consultant                             |
      |   11 | Modis CA     | Accounting / Human Resources  | Controller                             |
      |   12 | Modis CA     | Accounting / Human Resources  | HR Manager                             |
      |   13 | Modis CA     | Accounting / Human Resources  | HR Recruiter                           |
      |   14 | Modis CA     | Accounting / Human Resources  | HR Technical Recruiter                 |
      |   15 | Modis CA     | Accounting / Human Resources  | Payroll                                |
      |   16 | Modis CA     | Accounting / Human Resources  | HR Systems Analyst                     |
      |   17 | Modis CA     | Administrative / Clerical     | Administrative Assistant               |
      |   18 | Modis CA     | Administrative / Clerical     | Buyer                                  |
      |   19 | Modis CA     | Administrative / Clerical     | Customer Service                       |
      |   20 | Modis CA     | Administrative / Clerical     | Legal Assistant                        |
      |   21 | Modis CA     | Administrative / Clerical     | Receptionist                           |
      |   22 | Modis CA     | Administrative / Clerical     | Secretarial                            |
      |   23 | Modis CA     | Administrative / Clerical     | Collections                            |
      |   24 | Modis CA     | Administrative / Clerical     | Employee Services                      |
      |   25 | Modis CA     | Administrative / Clerical     | Clerical                               |
      |   26 | Modis CA     | Administrative / Clerical     | Call Center                            |
      |   27 | Modis CA     | Banking / Finance / Insurance | Actuary                                |
      |   28 | Modis CA     | Banking / Finance / Insurance | Bank Operations                        |
      |   29 | Modis CA     | Banking / Finance / Insurance | Bank Teller                            |
      |   30 | Modis CA     | Banking / Finance / Insurance | Banking Sales                          |
      |   31 | Modis CA     | Banking / Finance / Insurance | Claims                                 |
      |   32 | Modis CA     | Banking / Finance / Insurance | Financial Analyst                      |
      |   33 | Modis CA     | Banking / Finance / Insurance | Financial Sales                        |
      |   34 | Modis CA     | Banking / Finance / Insurance | Insurance Sales                        |
      |   35 | Modis CA     | Banking / Finance / Insurance | Insurance Operations                   |
      |   36 | Modis CA     | Banking / Finance / Insurance | Investments                            |
      |   37 | Modis CA     | Banking / Finance / Insurance | Loan                                   |
      |   38 | Modis CA     | Banking / Finance / Insurance | Stock Broker                           |
      |   39 | Modis CA     | Banking / Finance / Insurance | Underwriting                           |
      |   40 | Modis CA     | Banking / Finance / Insurance | Product Development                    |
      |   41 | Modis CA     | Call Center                   | Call Center                            |
      |   42 | Modis CA     | Content/Document Management   | Content                                |
      |   43 | Modis CA     | Data Warehouse                | Data Warehouse                         |
      |   44 | Modis CA     | Engineering                   | Aerospace                              |
      |   45 | Modis CA     | Engineering                   | Agriculture                            |
      |   46 | Modis CA     | Engineering                   | Bio-Medical                            |
      |   44 | Modis CA     | Engineering                   | Chemical                               |
      |   45 | Modis CA     | Engineering                   | Civil                                  |
      |   46 | Modis CA     | Engineering                   | Electrical                             |
      |   47 | Modis CA     | Engineering                   | Electronic                             |
      |   48 | Modis CA     | Engineering                   | Engineering Consulting                 |
      |   49 | Modis CA     | Engineering                   | Engineering Management                 |
      |   50 | Modis CA     | Engineering                   | Environmental                          |
      |   51 | Modis CA     | Engineering                   | Industrial                             |
      |   52 | Modis CA     | Engineering                   | Manufacturing                          |
      |   53 | Modis CA     | Engineering                   | Marine                                 |
      |   54 | Modis CA     | Engineering                   | Mechanical                             |
      |   55 | Modis CA     | Engineering                   | Metallurgical                          |
      |   56 | Modis CA     | Engineering                   | Mining                                 |
      |   57 | Modis CA     | Engineering                   | Nuclear                                |
      |   58 | Modis CA     | Engineering                   | Optical                                |
      |   59 | Modis CA     | Engineering                   | Packaging                              |
      |   60 | Modis CA     | Engineering                   | Petroleum                              |
      |   61 | Modis CA     | Engineering                   | Process                                |
      |   62 | Modis CA     | Engineering                   | Project                                |
      |   63 | Modis CA     | Engineering                   | Quality                                |
      |   64 | Modis CA     | Engineering                   | Structural                             |
      |   65 | Modis CA     | Entertainment                 | Accounting                             |
      |   66 | Modis CA     | Entertainment                 | Animation                              |
      |   67 | Modis CA     | Entertainment                 | Casting                                |
      |   68 | Modis CA     | Entertainment                 | Creative                               |
      |   69 | Modis CA     | Entertainment                 | DVD Production                         |
      |   70 | Modis CA     | Entertainment                 | Music                                  |
      |   65 | Modis CA     | Entertainment                 | Post Production                        |
      |   66 | Modis CA     | Entertainment                 | Production                             |
      |   67 | Modis CA     | Entertainment                 | Publicity                              |
      |   68 | Modis CA     | Entertainment                 | Research                               |
      |   69 | Modis CA     | Entertainment                 | Technology                             |
      |   70 | Modis CA     | Entertainment                 | Theatrical and Stage Production        |
      |   71 | Modis CA     | General / Other               | Assembly                               |
      |   72 | Modis CA     | General / Other               | Construction Worker                    |
      |   73 | Modis CA     | General / Other               | Day Laborer                            |
      |   74 | Modis CA     | General / Other               | Driver                                 |
      |   75 | Modis CA     | General / Other               | Electrician                            |
      |   76 | Modis CA     | General / Other               | Entertainment                          |
      |   77 | Modis CA     | General / Other               | Groundskeeping                         |
      |   78 | Modis CA     | General / Other               | Hotel Staff                            |
      |   79 | Modis CA     | General / Other               | Law Enforcement                        |
      |   80 | Modis CA     | General / Other               | Mechanic                               |
      |   81 | Modis CA     | General / Other               | Protective                             |
      |   82 | Modis CA     | General / Other               | Restaurant Staff                       |
      |   83 | Modis CA     | General / Other               | Skilled Trades                         |
      |   84 | Modis CA     | General / Other               | Travel                                 |
      |   85 | Modis CA     | General / Other               | Warehouse                              |
      |   86 | Modis CA     | General / Other               | Animal Groomer                         |
      |   87 | Modis CA     | General / Other               | Animal Trainer                         |
      |   88 | Modis CA     | General / Other               | General Automotive                     |
      |   89 | Modis CA     | General / Other               | Aircraft General Business              |
      |   90 | Modis CA     | General / Other               | Flight Operations                      |
      |   91 | Modis CA     | General / Other               | Warehouse - General Labor              |
      |   92 | Modis CA     | General / Other               | Shipping - Receving Clerk              |
      |   93 | Modis CA     | General / Other               | Warehouse - Pick                       |
      |   94 | Modis CA     | General / Other               | Forklift Driver                        |
      |   95 | Modis CA     | General / Other               | Driver - Class A                       |
      |   96 | Modis CA     | General / Other               | Driver - Class B                       |
      |   97 | Modis CA     | General / Other               | Driver - Non CDL                       |
      |   98 | Modis CA     | General / Other               | Manufacturing Production Technician    |
      |   99 | Modis CA     | General / Other               | Manufacturing Quality Control          |
      |  100 | Modis CA     | General / Other               | Transportation                         |
      |  101 | Modis CA     | General / Other               | General Hospitality                    |
      |  102 | Modis CA     | General / Other               | Design                                 |
      |  103 | Modis CA     | General / Other               | Fashion                                |
      |  104 | Modis CA     | General / Other               | Machine Operator                       |
      |  105 | Modis CA     | General / Other               | Machinist                              |
      |  106 | Modis CA     | Health Care                   | Administration                         |
      |  107 | Modis CA     | Health Care                   | Billing                                |
      |  108 | Modis CA     | Health Care                   | CNT                                    |
      |  109 | Modis CA     | Health Care                   | Dental Assistant                       |
      |  110 | Modis CA     | Health Care                   | Dentist                                |
      |  111 | Modis CA     | Health Care                   | Nursing                                |
      |  112 | Modis CA     | Health Care                   | Optician                               |
      |  113 | Modis CA     | Health Care                   | Patient Care                           |
      |  114 | Modis CA     | Health Care                   | Pharmacist                             |
      |  115 | Modis CA     | Health Care                   | Physician                              |
      |  116 | Modis CA     | Health Care                   | Radiation Technologist                 |
      |  117 | Modis CA     | Health Care                   | Therapist                              |
      |  118 | Modis CA     | Health Care                   | Regulatory                             |
      |  119 | Modis CA     | Health Care                   | Pharmaceutical - Clinical              |
      |  120 | Modis CA     | Health Care                   | Pharmaceutical Preclinical Development |
      |  121 | Modis CA     | Health Care                   | Research                               |
      |  122 | Modis CA     | Health Care                   | LPN                                    |
      |  123 | Modis CA     | Health Care                   | Medical Practitioner                   |
      |  124 | Modis CA     | Health Care                   | CNA                                    |
      |  125 | Modis CA     | Information Systems           | Business Analyst                       |
      |  126 | Modis CA     | Information Systems           | Consulting                             |
      |  127 | Modis CA     | Information Systems           | Database Administrator                 |
      |  128 | Modis CA     | Information Systems           | Database Developer                     |
      |  129 | Modis CA     | Information Systems           | Graphics                               |
      |  130 | Modis CA     | Information Systems           | Hardware Technician                    |
      |  131 | Modis CA     | Information Systems           | Hardware Engineer                      |
      |  132 | Modis CA     | Information Systems           | Help Desk                              |
      |  133 | Modis CA     | Information Systems           | Management                             |
      |  134 | Modis CA     | Information Systems           | Network Administrator                  |
      |  135 | Modis CA     | Information Systems           | Project Manager                        |
      |  136 | Modis CA     | Information Systems           | Quality Assurance                      |
      |  137 | Modis CA     | Information Systems           | Security                               |
      |  138 | Modis CA     | Information Systems           | Software Engineer                      |
      |  139 | Modis CA     | Information Systems           | Systems Administrator                  |
      |  140 | Modis CA     | Information Systems           | Systems Analyst                        |
      |  141 | Modis CA     | Information Systems           | Technical Writer                       |
      |  142 | Modis CA     | Information Systems           | Trainer                                |
      |  143 | Modis CA     | Information Systems           | Web Developer                          |
      |  145 | Modis CA     | Information Systems           | Configuration Management               |
      |  146 | Modis CA     | Information Systems           | Architect - IT                         |
      |  147 | Modis CA     | Information Systems           | Engineering Systems                    |
      |  148 | Modis CA     | Information Systems           | Mobile Developer                       |
      |  149 | Modis CA     | Health Care                   | Dietary                                |
      |  150 | Modis CA     | Health Care                   | Executive                              |
      |  151 | Modis CA     | Health Care                   | Home Healthcare                        |
      |  152 | Modis CA     | Health Care                   | Laboratory                             |
      |  152 | Modis CA     | Health Care                   | Medical Technician                     |
      |  155 | Modis CA     | Health Care                   | Medical Records                        |
      |  156 | Modis CA     | Health Care                   | Mental Health                          |
      |  157 | Modis CA     | Legal                         | Telecommunications                     |
      |  158 | Modis CA     | Legal                         | Technology                             |
      |  159 | Modis CA     | Legal                         | Administrative Law                     |
      |  160 | Modis CA     | Legal                         | Open                                   |
      |  161 | Modis CA     | Legal                         | Business Law                           |
      |  162 | Modis CA     | Legal                         | Estate Planning                        |
      |  163 | Modis CA     | Legal                         | Antitrust                              |
      |  164 | Modis CA     | Legal                         | Entertainment and Sports               |
      |  165 | Modis CA     | Legal                         | International                          |
      |  166 | Modis CA     | Legal                         | Immigration                            |
      |  167 | Modis CA     | Legal                         | Tax                                    |
      |  168 | Modis CA     | Legal                         | Environmental                          |
      |  169 | Modis CA     | Legal                         | Labor and Employment                   |
      |  170 | Modis CA     | Legal                         | Litigation                             |
      |  171 | Modis CA     | Legal                         | Maritime                               |
      |  172 | Modis CA     | Legal                         | Real Property                          |
      |  173 | Modis CA     | Legal                         | Tort                                   |
      |  174 | Modis CA     | Legal                         | Legal Nursing                          |
      |  175 | Modis CA     | Legal                         | Appellate Practice                     |
      |  176 | Modis CA     | Legal                         | Banking and Commercial Finance         |
      |  177 | Modis CA     | Legal                         | Bankruptcy                             |
      |  178 | Modis CA     | Legal                         | Contracts                              |
      |  179 | Modis CA     | Legal                         | ERISA                                  |
      |  180 | Modis CA     | Legal                         | Family                                 |
      |  181 | Modis CA     | Legal                         | Government Contracts                   |
      |  182 | Modis CA     | Legal                         | Health Care                            |
      |  183 | Modis CA     | Legal                         | Insurance                              |
      |  184 | Modis CA     | Legal                         | Intellectual Property                  |
      |  185 | Modis CA     | Legal                         | Litigation - Civil                     |
      |  186 | Modis CA     | Legal                         | Litigatin - Criminal                   |
      |  187 | Modis CA     | Legal                         | Military                               |
      |  188 | Modis CA     | Legal                         | Municipal Finance                      |
      |  189 | Modis CA     | Legal                         | Securities                             |
      |  190 | Modis CA     | Legal                         | Trust and Estates                      |
      |  191 | Modis CA     | Legal                         | Workers Comp                           |
      |  192 | Modis CA     | Legal                         | Corporate Counsel                      |
      |  193 | Modis CA     | Management                    | Administration                         |
      |  194 | Modis CA     | Management                    | Construction                           |
      |  195 | Modis CA     | Management                    | Consultant                             |
      |  196 | Modis CA     | Management                    | Finance                                |
      |  197 | Modis CA     | Management                    | Laboratory                             |
      |  198 | Modis CA     | Management                    | Maintenance                            |
      |  199 | Modis CA     | Management                    | Manufacturing                          |
      |  200 | Modis CA     | Management                    | Marketing                              |
      |  201 | Modis CA     | Management                    | Non-Profit                             |
      |  202 | Modis CA     | Management                    | Purchasing                             |
      |  203 | Modis CA     | Management                    | R & D                                  |

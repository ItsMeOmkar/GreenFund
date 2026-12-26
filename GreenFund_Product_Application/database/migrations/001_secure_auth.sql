ALTER TABLE registertbl
    MODIFY Uemail VARCHAR(254) NOT NULL,
    MODIFY Upassword VARCHAR(255) NOT NULL;

ALTER TABLE companyregistertbl
    MODIFY Cemail VARCHAR(254) NOT NULL,
    MODIFY Cpassword VARCHAR(255) NOT NULL;

CREATE UNIQUE INDEX uq_registertbl_uemail ON registertbl (Uemail);
CREATE UNIQUE INDEX uq_companyregistertbl_cemail ON companyregistertbl (Cemail);

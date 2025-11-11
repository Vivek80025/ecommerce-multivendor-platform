import {
  Button,
  CircularProgress,
  Step,
  StepLabel,
  Stepper,
  TextField,
} from "@mui/material";
import { useFormik } from "formik";
import { useState } from "react";
import BecomeSellerFormStep1 from "./BecomeSellerFormStep1";
import BecomeSellerFormStep2 from "./BecomeSellerFormStep2";
import BecomeSellerFormStep3 from "./BecomeSellerFormStep3";
import BecomeSellerFormStep4 from "./BecomeSellerFormStep4";
import { useAppDispatch, useAppSelector } from "../../../State/Store";
import { createSeller } from "../../../State/seller/sellerAuthSlice";
import { sellerLogin } from "../../../State/seller/sellerAuthSlice";
import { useNavigate } from "react-router-dom";
import { MuiOtpInput } from 'mui-one-time-password-input'

const steps = [
  "Tax Details & Mobile",
  "Pickup Address",
  "Bank Details",
  "Supplier Details",
];
const SellerAccountForm = () => {
  const [activeStep, setActiveStep] = useState(0);
  const dispatch = useAppDispatch();
  const navigate = useNavigate();
  const { sellerAuthSlice } = useAppSelector((store) => store);

  const [isVerify, setIsVerify] = useState(false);
  const [otp, setOtp] = useState("");

  const handleStep = (value: number) => {
    (activeStep < steps.length - 1 || (activeStep > 0 && value == -1)) &&
      setActiveStep(activeStep + value);

    value != -1 && activeStep == steps.length - 1 && handleCreateAccount();
  };

  const handleCreateAccount = () => {
    console.log("create account");
  };

  // const validationSchema = Yup.object({
  //   mobile: Yup.string()
  //     .required("Mobile number is required")
  //     .matches(/^\d{10}$/, "Enter a valid 10-digit mobile number"),
  //   GSTIN: Yup.string().required("GSTIN is required"),

  //   pickupAddress: Yup.object({
  //     name: Yup.string().required("Name is required"),
  //     mobile: Yup.string().required("Mobile is required"),
  //     pinCode: Yup.string().required("Pin Code is required"),
  //     address: Yup.string().required("Address is required"),
  //     locality: Yup.string().required("Locality is required"),
  //     city: Yup.string().required("City is required"),
  //     state: Yup.string().required("State is required"),
  //   }),

  //   bankDetails: Yup.object({
  //     accountNumber: Yup.string().required("Account Number is required"),
  //     ifscCode: Yup.string().required("IFSC Code is required"),
  //     accountHolderName: Yup.string().required(
  //       "Account Holder Name is required"
  //     ),
  //   }),

  //   businessDetails: Yup.object({
  //     businessName: Yup.string().required("Business Name is required"),
  //   }),

  //   sellerName: Yup.string().required("Seller Name is required"),
  //   email: Yup.string().email("Invalid email").required("Email is required"),
  //   password: Yup.string().required("Password is required"),
  // });

  const formik = useFormik({
    initialValues: {
      mobile: "",
      otp: "",
      GSTIN: "",
      pickupAddress: {
        name: "",
        mobile: "",
        pinCode: "",
        address: "",
        locality: "",
        city: "",
        state: "",
      },
      bankDetails: {
        accountNumber: "",
        ifscCode: "",
        accountHolderName: "",
      },
      sellerName: "",
      email: "",
      businessDetails: {
        businessName: "",
        businessEmail: "",
        businessMobile: "",
        logo: "",
        banner: "",
        businessAddress: "",
      },
      password: "",
    },
    onSubmit: async (values) => {
      console.log(values, "formik submitted");
      console.log("Full Form Data:", values);

      const result = await dispatch(createSeller(values));

      if (result.meta.requestStatus === "fulfilled") {
        setIsVerify(true);
      }
    },
  });

  const handleSubmit = () => {
    //submit form data to server
    formik.handleSubmit();
    console.log("Form Submitted");
  };

  const handleVerifyOtp = async () => {
    if (!otp) {
      alert("Please enter OTP");
      return;
    }
    console.log("Verifying OTP:", otp);
    // Login the seller after verification
    await dispatch(
      sellerLogin({
        values: { email: formik.values.email, otp },
        navigate,
      })
    );
    setIsVerify(false);
  };

  // if(true){
  //   return (
  //     <div className="space-y-8 mt-10">
  //       <h2 className="text-lg font-semibold text-center text-green-600">
  //         Verification Email Sent!
  //       </h2>
  //       <p className="text-center text-gray-600">
  //         Enter the OTP sent to <strong>{formik.values.email}</strong>
  //       </p>

  //       <TextField
  //         fullWidth
  //         label="Enter OTP"
  //         value={otp}
  //         onChange={(e:any) => setOtp(e.target.value)}
  //       />

  //       <Button
  //         variant="contained"
  //         color="primary"
  //         fullWidth
  //         onClick={handleVerifyOtp}
  //       >
  //         Verify & Complete Login
  //       </Button>
  //     </div>
  //   );
  // }

  return (
    <div>
      <Stepper activeStep={activeStep} alternativeLabel>
        {steps.map((label) => (
          <Step key={label}>
            <StepLabel>{label}</StepLabel>
          </Step>
        ))}
      </Stepper>
      <section className="mt-20 space-y-10">
        {isVerify ? (
          <div className="space-y-5">
            <h2 className="text-lg font-semibold text-center text-green-600">
              Verification Email Sent!
            </h2>
            <div className="space-y-2">
              <p className="text-sm text-center text-gray-600">
              Enter the OTP sent to your email
            </p>

            {/* <TextField
              fullWidth
              label="Enter OTP"
              value={otp}
              onChange={(e: any) => setOtp(e.target.value)}
            /> */}
            <div className="px-5">
              <MuiOtpInput length={6} value={otp} onChange={(newValue)=>setOtp(newValue)} />
            </div>
            
            </div>

            <div>
              <Button
              variant="contained"
              color="primary"
              fullWidth
              onClick={handleVerifyOtp}
            >
              Verify Email
            </Button>
            </div>
          </div>
        ) : (
          <>
            <div>
              {activeStep == 0 ? <BecomeSellerFormStep1 formik={formik} /> : ""}
              {activeStep == 1 ? <BecomeSellerFormStep2 formik={formik} /> : ""}
              {activeStep == 2 ? <BecomeSellerFormStep3 formik={formik} /> : ""}
              {activeStep == 3 ? <BecomeSellerFormStep4 formik={formik} /> : ""}
            </div>

            <div className="flex justify-between items-center">
              <Button
                onClick={() => handleStep(-1)}
                variant="contained"
                disabled={activeStep == 0}
              >
                Back
              </Button>
              <Button
                disabled={sellerAuthSlice.loading}
                onClick={
                  activeStep === steps.length - 1
                    ? handleSubmit
                    : () => handleStep(1)
                }
                variant="contained"
              >
                {activeStep === steps.length - 1 ? (
                  sellerAuthSlice.loading ? (
                    <CircularProgress
                      size="small"
                      sx={{ width: "27px", height: "27px" }}
                    />
                  ) : (
                    "create account"
                  )
                ) : (
                  "Continue"
                )}
              </Button>
            </div>
          </>
        )}
      </section>
    </div>
  );
};

export default SellerAccountForm;

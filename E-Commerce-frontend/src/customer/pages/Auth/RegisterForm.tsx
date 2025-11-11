import { useEffect, useState } from "react";
import { useAppDispatch, useAppSelector } from "../../../State/Store";
import { useFormik } from "formik";
import { sendLoginSignupOtp, signup } from "../../../State/AuthSlice";
import { Button, CircularProgress, TextField } from "@mui/material";
import { useNavigate } from "react-router-dom";
import { MuiOtpInput } from "mui-one-time-password-input";

const RegisterForm = () => {
  const navigate = useNavigate();
  const dispatch = useAppDispatch();
  const { auth } = useAppSelector((store) => store);

  const [timer, setTimer] = useState<number>(30);

  const [isTimerActive, setIsTimerActive] = useState<boolean>(false);

  const [otp, setOtp] = useState("");

  const formik = useFormik({
    initialValues: {
      email: "",
      otp: "",
      fullName: "",
    },
    onSubmit: (values) => {
      console.log("Signup Submited-", values, navigate);
      dispatch(signup({ values, navigate }));
    },
  });

  const handleResendOTP = () => {
    // Implement OTP resend logic

    const formattedEmail = "signing_" + formik.values.email;

    console.log(formattedEmail);
    dispatch(sendLoginSignupOtp({ email: formattedEmail }));
    console.log("Resend OTP");
    setTimer(30);
    setIsTimerActive(true);
  };

  const handleSendOtp = () => {
    dispatch(sendLoginSignupOtp({ email: formik.values.email }));
  };

  useEffect(() => {
    let interval: any;

    if (isTimerActive) {
      interval = setInterval(() => {
        setTimer((prev) => {
          if (prev === 1) {
            clearInterval(interval);
            setIsTimerActive(false);
            return 30; // Reset timer for next OTP request
          }
          return prev - 1;
        });
      }, 1000);
    }

    return () => {
      if (interval) clearInterval(interval);
    };
  }, [isTimerActive]);

  useEffect(() => {
    formik.setFieldValue("otp", otp);
  }, [otp]);

  return (
    <div>
      <h1 className="text-center font-bold text-xl text-primary-color pb-8">
        Signup
      </h1>

      <div className="flex flex-col gap-5">
        <div>
          <TextField
            fullWidth
            name="email"
            label="Enter Your Email"
            value={formik.values.email}
            onChange={formik.handleChange}
            onBlur={formik.handleBlur}
            error={formik.touched.email && Boolean(formik.errors.email)}
            helperText={formik.touched.email && formik.errors.email}
          />
        </div>
        {auth.otpSent && (
          <div className="flex flex-col gap-5">
            <div className="space-y-3">
              <p className="text-sm text-center text-gray-600">
                Enter Otp sent to your email
              </p>
              <div className="">
                <MuiOtpInput
                  length={6}
                  value={otp}
                  onChange={(newValue) => setOtp(newValue)}
                />
              </div>
            </div>

            <p className="text-xs space-x-2">
              {isTimerActive ? (
                <span>Resend OTP in {timer} seconds</span>
              ) : (
                <>
                  Didn’t receive OTP?{" "}
                  <span
                    onClick={handleResendOTP}
                    className="text-teal-600 cursor-pointer hover:text-teal-800 font-semibold"
                  >
                    Resend OTP
                  </span>
                </>
              )}
            </p>
            {formik.touched.otp && formik.errors.otp && (
              <p>{formik.errors.otp as string}</p>
            )}

            <div>
              <TextField
                fullWidth
                name="fullName"
                label="Full Name"
                value={formik.values.fullName}
                onChange={formik.handleChange}
                onBlur={formik.handleBlur}
                error={
                  formik.touched.fullName && Boolean(formik.errors.fullName)
                }
                helperText={formik.touched.fullName && formik.errors.fullName}
              />
            </div>
          </div>
        )}

        <div>
          {auth.otpSent ? (
            <Button
              onClick={() => formik.handleSubmit()}
              variant="contained"
              fullWidth
              sx={{ py: "11px" }}
            >
              Signup
            </Button>
          ) : (
            <Button
              onClick={handleSendOtp}
              variant="contained"
              fullWidth
              sx={{ py: "11px", my: "10px" }}
            >
              {auth.loading ? <CircularProgress /> : "Sent Otp"}
            </Button>
          )}
        </div>
      </div>
    </div>
  );
};

export default RegisterForm;

import { Box, TextField } from "@mui/material";
const BecomeSellerFormStep1 = ({ formik }: any) => {
  return (
    <Box>
      <div className="space-y-9">
        <div>
          <TextField
            fullWidth
            name="mobile"
            label="Mobile Number"
            value={formik.values.mobile}
            onChange={formik.handleChange}
            error={Boolean(formik.touched.mobile && formik.errors.mobile)}
            helperText={
              formik.touched.mobile && formik.errors.mobile
                ? formik.errors.mobile
                : ""
            }
          />
        </div>

        <div>
          <TextField
            fullWidth
            name="GSTIN"
            label="GSTIN Number"
            value={formik.values.GSTIN}
            onChange={formik.handleChange}
            error={Boolean(formik.touched.GSTIN && formik.errors.GSTIN)}
            helperText={
              formik.touched.GSTIN && formik.errors.GSTIN
                ? formik.errors.GSTIN
                : ""
            }
          />
        </div>
      </div>
    </Box>
  );
};

export default BecomeSellerFormStep1;

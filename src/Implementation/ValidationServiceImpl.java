package Implementation;

public class ValidationServiceImpl implements ValidationService{

        @Override
        public boolean isUserNameValid(String userName) {
            if (userName == null) {
                return false;
            }
            if (userName.length() < 7) {
                return false;
            }
            char firstChar = userName.charAt(0);
            if (!Character.isUpperCase(firstChar)) {
                return false;
            }

            return true;
        }


        @Override
        public boolean isPasswordValid(String password) {
            if (password == null || password.length() < 7) {
                return false;
            }

            boolean hasUpper = false;
            boolean hasLower = false;
            boolean hasDigit = false;
            boolean hasSpecial = false;

            for (char c : password.toCharArray()) {
                if (Character.isUpperCase(c)) {
                    hasUpper = true;
                } else if (Character.isLowerCase(c)) {
                    hasLower = true;
                } else if (Character.isDigit(c)) {
                    hasDigit = true;
                } else {
                    hasSpecial = true;
                }
            }

            return hasUpper && hasLower && hasDigit && hasSpecial;
        }

        @Override
        public boolean isAgeValid(Integer age) {
            if(age==null || age<20){
                return false;
            }
            return true;
        }

        @Override
        public boolean isPhoneNumberValid(String phoneNumber) {
            if(phoneNumber ==null){
                return false;
            }

            if( phoneNumber.length() != 12){
                return false;
            }
            if (!phoneNumber.startsWith("20" )){
                return false;
            }
            return true;
        }
    }


package com.jsp.grants.util;

import java.math.BigInteger;
import java.security.SecureRandom;

public class SequenceGeneratorUtil {
    public static BigInteger generateAltKey(){
        return new BigInteger(63,new SecureRandom());
    }
}

class SolutionWithBigInteger {
    public String gcdOfStrings(String str1, String str2) {
        return (str1 + str2).equals(str2 + str1) ? 
            str1.substring(0, 
            new BigInteger.valueOf(str1.length()).gcd(str2.length()).intValue())
            :
            "";
    }
}
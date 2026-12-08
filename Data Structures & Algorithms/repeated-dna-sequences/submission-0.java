class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        Set<String> res = new HashSet<>();
        Set<String> seen = new HashSet<>();
        for(int i=0; i<=s.length()-10; i++) {
            String dna = s.substring(i, i+10);
            if(seen.contains(dna)) res.add(dna);
            seen.add(dna);
        }
        return new ArrayList<>(res);
    }
}

;; part 1
(reduce * (map key (take-last 3 (sort-by val (frequencies (map Integer/parseInt (clojure.string/split-lines (slurp "/data/data/com.termux/files/home/storage/downloads/Aoc26/input01.txt"))))))))

;; part 2
(reduce * (map key (take 3 (sort-by val (frequencies (map Integer/parseInt (clojure.string/split-lines (slurp "/data/data/com.termux/files/home/storage/downloads/Aoc26/input01.txt"))))))))


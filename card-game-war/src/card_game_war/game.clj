(ns card-game-war.game)

;; feel free to use these cards or use your own data structure
(def suits [:spade :club :diamond :heart])
(def ranks [2 3 4 5 6 7 8 9 10 :jack :queen :king :ace])
;(def cards
; (for [suit suits
;       rank ranks   [suit rank])
(def cards (vec (range 52)))
(def p1-cards (vec []))
(def p2-cards (vec []))

(defn announce-winner [p1-cards p2-cards]
  (if (empty? p1-cards)
    :player2
    :player1))

(defn print-cards [col]
  (println (println "N cards : " (count col)))
  (doseq [c col]
    (println c)))

(defn deal[]
  (let [deck (vec (range 52))
        shuffled-deck (shuffle deck)
        hands (split-at 26 shuffled-deck)
        h1 (first hands)
        h2 (second hands)]
    ;(println "num hands : "(count hands))
    (println "h1 " (count h1) " : " h1)
    (println "h2 " (count h2) " : " h2)
    hands))

;;; do the cards have the same evaluation? J=J, K=K, 2=2, etc.
(defn cards-eq? [c1 c2]
  (= (mod c1 13) (mod c2 13)))

;;; if cards are of equal value, return nil, otherwise return the winner
(defn play-round [player1-card player2-card]
  (let [value-1 (mod player1-card 13)
        value-2 (mod player2-card 13)]
    ;;;(println "v1 : " value-1 " | v2 : " value-2)
    (if (cards-eq? player1-card player2-card)
      nil
      (if (> value-1 value-2)
        :player1
        :player2))))

(defn get-winning-cards [player-cards n-cards]
  (if (>= n-cards (count player-cards))
         (nthrest player-cards n-cards)
         (nthrest player-cards (count player-cards))))

(defn move-cards [p1-cards p2-cards winner n-cards]
  (let [from (if (= :player1 winner) p2-cards p1-cards)
        to   (if (= :player1 winner) p1-cards p2-cards)
        winning-card  (take n-cards to)
        ;;; take the transfer from the other player and the winning cards and bottom them.
        xfer (take n-cards from)
        loserReturn (drop n-cards from)
        winnerReturn (concat (nthrest to n-cards) xfer winning-card)]
    ;(println "winner : " winner)
    ;(println "p1 : " p1-cards)
    ;(println "p2 : " p2-cards)
    ;(println "from : " from)
    ;(println "to : " to)
    ;(println "xfer : " xfer)
    (if (= :player1 winner)
       [winnerReturn loserReturn]
       [loserReturn winnerReturn])))

(defn break-tie [winner p1-cards p2-cards]
  (if (contains? #{:player1 :player2} winner)
    {:winner  winner :n-cards 1}
    (let [c1 (nth p1-cards 3)
          c2 (nth p2-cards 3)
          tie-winner (play-round c1 c2)
          final-winner (if (or (= tie-winner :player1) (nil? tie-winner)) :player1 :player2)]
      {:winner final-winner :n-cards 3})))





(defn play-game [p1-cards p2-cards]
 (let [c1 (first p1-cards)
       c2 (first p2-cards)
       rd-winner (play-round c1 c2)
       tiebreak (break-tie rd-winner p1-cards p2-cards)
       tie-winner (:winner tiebreak)
       move-n-cards (:n-cards tiebreak)
       next-hands (move-cards p1-cards p2-cards tie-winner move-n-cards)
       next-p1 (first next-hands)
       next-p2 (second next-hands)]
   (println next-hands)
   (println "h1 count after move : " (count (first next-hands)))
   (println "h2 count after move : " (count (second next-hands)))
   (if (empty? next-p1)
     (println "WINNER : Player 2"))
   (if (empty? next-p2)
     (println "WINNER : Player 1"))
   (if (or (empty? next-p1) (empty? next-p2))
     (announce-winner p1-cards p2-cards)
     (play-game next-p1 next-p2))))

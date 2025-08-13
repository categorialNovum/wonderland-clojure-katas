(ns card-game-war.game-test
  (:require [clojure.test :refer :all]
            [card-game-war.game :refer :all]))

(def player-hands (deal))
(def h1 (first player-hands))
(def h2 (second player-hands))
;(def post-pop-hand (pop h1))
(def two-clubs 13)
(def two-hearts 26)
(def ace-spades 12)
(def queen-diamonds 49)
(def king-clubs 24)
(def jack-hearts 48)

;; fill in  tests for your game
(deftest test-play-round
  (testing "the highest rank wins the cards in the round"
    (is (= 1 1)))
  (testing "do we have the right number of hands?"
    (is (= 2 (count player-hands))))
  (testing "do we have the right number of cards in each hand?"
    (is
      (= 26 (count h1)))
    (is
      (= 26 (count h2)))
    )
  (testing "queens are higher rank than jacks"
    (= queen-diamonds (play-round queen-diamonds jack-hearts)))
  (testing "kings are higher rank than queens"
    (= king-clubs (play-round queen-diamonds king-clubs)))
  (testing "aces are higher rank than kings"
    (= ace-spades (play-round ace-spades king-clubs)))
  (testing "Do we get nil when playing equal value cards?"
    (nil? (play-round two-clubs two-hearts)))
  (println (play-round (first h1) (first h2)))
  )




  (deftest test-play-game
    (testing "the player loses when they run out of cards"
      (contains? #{:player1 :player2} (play-game h1 h2))))


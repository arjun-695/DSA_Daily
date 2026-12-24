# UNIQUE VISION Programming Contest 2026 Christmas (AtCoder Beginner Contest 489)

- **Date**: 2026-12-22
- **Contest**: [ABC 489 on AtCoder](https://atcoder.jp/contests/abc489)
- **Editorial Video**: [YouTube Editorial (ABC 489)](https://www.youtube.com/watch?v=arSpwzXHEm4) — **Watch ONLY after attempting!**

## Problems

| Problem | Title | Points | AtCoder Link | Java File |
| :---: | :--- | :---: | :--- | :--- |
| A | Advent Calendar | 100 | [abc489_a](https://atcoder.jp/contests/abc489/tasks/abc489_a) | [A/Main.java](A/Main.java) |
| B | Matchups | 200 | [abc489_b](https://atcoder.jp/contests/abc489/tasks/abc489_b) | [B/Main.java](B/Main.java) |
| C | Meeting Room Reservation | 300 | [abc489_c](https://atcoder.jp/contests/abc489/tasks/abc489_c) | [C/Main.java](C/Main.java) |
| D | Christmas Wish Exchange | 400 | [abc489_d](https://atcoder.jp/contests/abc489/tasks/abc489_d) | [D/Main.java](D/Main.java) |
| E | Two Santas | 450 | [abc489_e](https://atcoder.jp/contests/abc489/tasks/abc489_e) | [E/Main.java](E/Main.java) |
| F | Koch Curve | 525 | [abc489_f](https://atcoder.jp/contests/abc489/tasks/abc489_f) | [F/Main.java](F/Main.java) |
| G | LCA Hash | 625 | [abc489_g](https://atcoder.jp/contests/abc489/tasks/abc489_g) | [G/Main.java](G/Main.java) |

## Compile & Run (PowerShell)

```powershell
javac Main.java; java Main
```

---

## A: Advent Calendar
[abc489_a](https://atcoder.jp/contests/abc489/tasks/abc489_a)

Doors `1..24` are opened one per morning starting December 1. Given `D` (`1 <= D <= 24`), print how many doors are still closed on the evening of December `D`.

**Samples:**
- `20` -> `4`
- `24` -> `0`
- `17` -> `7`

## B: Matchups
[abc489_b](https://atcoder.jp/contests/abc489/tasks/abc489_b)

Given `N` (`2 <= N <= 100`) players and `M` (`1 <= M <= 100`) matches `(A_i, B_i)` (`A_i != B_i`), count the number of distinct pairs of players who played against each other.

**Samples:**
- `4 5` / `1 3`, `2 3`, `3 2`, `1 4`, `1 3` -> `3`
- `2 4` / `1 2` (x4) -> `1`
- `25 30` / `(30 match pairs)` -> `30`

## C: Meeting Room Reservation
[abc489_c](https://atcoder.jp/contests/abc489/tasks/abc489_c)

`N` (`1 <= N <= 2 * 10^5`) meeting rooms have reservations `[L_i, R_i)` (`0 <= L_i < R_i <= 10^9`). Answer `Q` (`1 <= Q <= 2 * 10^5`) independent queries `[S_j, E_j)` (`0 <= S_j < E_j <= 10^9`): how many rooms are completely free throughout `[S_j, E_j)`?

**Samples:**
- `3 4` / `1 3`, `2 6`, `5 8` / `3 5`, `2 4`, `1 8`, `8 9` -> `2`, `1`, `0`, `3`
- `3 4` / `0 1`, `1 1000000000`, `0 1` / `0 1`, `1 1000000000`, `0 1000000000`, `1 1000000000` -> `1`, `2`, `0`, `2`

## D: Christmas Wish Exchange
[abc489_d](https://atcoder.jp/contests/abc489/tasks/abc489_d)

`N` (`2 <= N <= 2 * 10^5`) people numbered `1..N`. Person `i` brought gift `i` and wants gift `A_i` (`1 <= A_i <= N`, `A_i != i`). Assign each person either gift `A_i` or gift `i` so no two people get the same gift. Find the maximum number of people who get their wanted gift.

**Samples:**
- `5` / `2 3 1 3 4` -> `3`
- `2` / `2 1` -> `2`
- `9` / `6 3 5 7 2 4 4 7 3` -> `5`

## E: Two Santas
[abc489_e](https://atcoder.jp/contests/abc489/tasks/abc489_e)

`M` houses `1..M` are arranged in a circle. Two indistinguishable Santas each follow one of `N` (`2 <= N <= 2 * 10^5`, `2 <= M <= 2N`) plans `(S_i, L_i)` (`1 <= S_i <= M`, `1 <= L_i < M`, distinct pairs): start at `S_i` and deliver to `L_i` consecutive houses clockwise. Count the number of ways to choose plans for the two Santas so every house receives at least one present.

**Samples:**
- `6 10` / `1 4`, `1 5`, `9 2`, `6 5`, `3 5`, `8 9` -> `3`
- `3 6` / `4 3`, `2 2`, `5 1` -> `0`
- `25 50` / (25 plans) -> `43`

## F: Koch Curve
[abc489_f](https://atcoder.jp/contests/abc489/tasks/abc489_f)

Given string `S` of `'F'`, `'L'`, `'R'` (`1 <= |S| <= 100`), `K` (`0 <= K <= 100`), and `W` (`1 <= W <= 10^18`). Starting from `T_0 = "F"`, `T_{i+1}` replaces every `'F'` in `T_i` with `S`. Let `T` be the first `W` characters of `T_K` (`|T_K| >= W`). Starting at `(0, 0)` facing `(1, 0)` (`F` = step 1, `L` = left 60 deg, `R` = right 60 deg), find the minimum `'F'` deletions from `T` so you end at `(0, 0)`.

**Samples:**
- `FLFRRFLF` / `3 148` -> `34`
- `FF` / `100 10000000000` -> `10000000000`
- `FFFLLLFRFFFLFFFFFRFFFFFFFFFFLFFRRFLFFFFFFFFFRFFFFF` / `74 998244353998244353` -> `138971`

## G: LCA Hash
[abc489_g](https://atcoder.jp/contests/abc489/tasks/abc489_g)

Given a tree with `N` (`2 <= N <= 2 * 10^5`) vertices rooted at `1` (parents `p_2..p_N`) and values `v_1..v_N` (`1 <= v_i < 998244353`). Initially `u_1..u_N = 0`. For each `i = 1..N`, let `a = (a_1, ..., a_k)` be all descendants of `i` (including `i`) in increasing vertex-number order; for `j = 1..k-1`, add `2^j * v_i` to `u_{LCA(a_j, a_{j+1})}`. Print `u_1..u_N mod 998244353`.

**Samples:**
- `4` / `4 1 1` / `1 2 3 4` -> `14`, `0`, `0`, `8`
- `6` / `1 1 1 2 1` / `1 7 9 4 6 4` -> `62`, `14`, `0`, `0`, `0`, `0`
- `10` / `5 1 6 1 5 5 9 3 6` / `207478896 ... 365433553` -> `928210329`, `0`, `540859127`, `0`, `362931151`, `141173549`, `0`, `0`, `508538155`, `0`

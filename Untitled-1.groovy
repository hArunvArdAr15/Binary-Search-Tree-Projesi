Dizimiz:

[7, 5, 1, 8, 3, 6, 0, 9, 4, 2]

🔹 1. Root seçimi

İlk eleman 7 → Root olur.

root = 7

🔹 2. Elemanları sırayla ekleyelim

5 < 7 → root’un soluna.

      7
     /
    5


1 < 7, < 5 → 5’in soluna.

      7
     /
    5
   /
  1


8 > 7 → root’un sağına.

      7
     / \
    5   8
   /
  1


3 < 7, < 5, > 1 → 1’in sağına.

      7
     / \
    5   8
   /
  1
   \
    3


6 < 7, > 5 → 5’in sağına.

      7
     / \
    5   8
   / \
  1   6
   \
    3


0 < 7, < 5, < 1 → 1’in soluna.

      7
     / \
    5   8
   / \
  1   6
 / \
0   3


9 > 7, > 8 → 8’in sağına.

      7
     / \
    5   8
   / \     \
  1   6     9
 / \
0   3


4 < 7, < 5, > 1, > 3 → 3’ün sağına.

      7
     / \
    5   8
   / \     \
  1   6     9
 / \
0   3
     \
      4


2 < 7, < 5, > 1, < 3 → 3’ün soluna.

      7
     / \
    5   8
   / \     \
  1   6     9
 / \
0   3
   / \
  2   4

🔹 Sonuç (BST tamamlandı)
            7
          /   \
         5     8
        / \      \
       1   6      9
      / \
     0   3
        / \
       2   4

🔹 Açıklama (örnek anlatım)

Root 7’dir.

Root’un solunda 5, sağında 8 vardır.

5’in solunda 1, sağında 6 bulunur.

1’in solunda 0, sağında 3 vardır.

3’ün solunda 2, sağında 4 vardır.

8’in sağında 9 vardır.
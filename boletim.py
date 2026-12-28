notas = [7.0,8.0,5.0,9.0,6.0]
media = sum(notas) / len(notas) 
maior = max(notas)
menor = min(notas)
acima = 0
for nota in notas:
    if nota > media:
        acima = acima + 1
print("Media:", media)
print("Maior nota:", maior)
print("Menor nota:", menor)
print("Acima da Media:", acima)
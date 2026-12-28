notas = []
for i in range(1, 6):
    nota = float(input("Digite a nota: "))
    notas.append(nota) 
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
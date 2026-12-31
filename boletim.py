def calcular_media(notas) :
    return sum(notas) /len(notas)
notas = []
for i in range(1, 6):
    nota = float(input("Digite a nota: "))
    notas.append(nota) 
media = calcular_media(notas) 
def maior_nota(notas) :
    return max(notas) 
def menor_nota(notas): 
    return min(notas)
maior = maior_nota(notas)
menor = menor_nota(notas) 
def contar_acima(notas,media): 
    acima = 0
    for nota in notas:
         if nota > media:
            acima = acima + 1 
    return acima 
acima = contar_acima(notas,media) 
print("Media:", media)
print("Maior nota:", maior)
print("Menor nota:", menor)
print("Acima da Media:", acima) 
if media >= 6.0:
    print("Situacao: Aprovado")
else:
    print("Situacao: Recuperacao")
        
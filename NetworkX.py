import networkx as net


def leer_red(nombre_archivo):
    grafo = net.DiGraph()

    try:
        with open(nombre_archivo, "r") as archivo:

            for fila in archivo:
                datos = fila.strip().split()

                if len(datos) != 3:
                    continue

                origen = datos[0]
                destino = datos[1]
                costo = float(datos[2])

                grafo.add_edge(origen, destino, weight=costo)

        return grafo

    except FileNotFoundError:
        print(f"No fue posible localizar el archivo: {nombre_archivo}")
        return None


def calcular_centro(grafo):

    caminos = net.floyd_warshall(grafo)

    valores = {}

    for nodo_destino in grafo.nodes():

        distancia_maxima = 0
        conectado = True

        for nodo_origen in grafo.nodes():

            if nodo_origen == nodo_destino:
                continue

            distancia_actual = caminos[nodo_origen][nodo_destino]

            if distancia_actual == float("inf"):
                conectado = False
                break

            distancia_maxima = max(distancia_maxima, distancia_actual)

        if conectado:
            valores[nodo_destino] = distancia_maxima

    return valores


def ejecutar():

    red = leer_red("Lugares.txt")

    if not red or red.number_of_nodes() == 0:
        return

    resultados = calcular_centro(red)

    if len(resultados) == 0:
        print("No existe un centro válido en el grafo.")
        return

    nodo_central = min(resultados, key=resultados.get)

    print(f"El centro de la red es: {nodo_central}")


if __name__ == "__main__":
    ejecutar()
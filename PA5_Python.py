import random
import itertools

def generate_graph(n):
    graph = {}
    for i in range(n):
        graph[i] = {}
        for j in range(i+1, n):
            graph[i][j] = random.randint(1, 100)
            graph[j][i] = graph[i][j]
    return graph

def calculate_weight(cycle, graph):
    total_weight = 0
    for i in range(len(cycle) - 1):
        total_weight += graph[cycle[i]][cycle[i+1]]
    total_weight += graph[cycle[-1]][cycle[0]]
    return total_weight

def tsp_random_search(n, steps):
    graph = generate_graph(n)
    best_cycle = None
    best_weight = float('inf')

    for _ in range(steps):
        cycle = list(range(n))
        random.shuffle(cycle)
        weight = calculate_weight(cycle, graph)

        if weight < best_weight:
            best_weight = weight
            best_cycle = cycle

    return best_cycle, best_weight

n = int(input("Enter the number of vertices (n > 3): "))
steps = int(input("Enter the number of random search steps: "))

best_cycle, best_weight = tsp_random_search(n, steps)
print(f"Best Hamiltonian cycle: {best_cycle}")
print(f"Total edge weight: {best_weight}")
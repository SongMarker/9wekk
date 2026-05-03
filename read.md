def get_wood(trees, H):
    total = 0
    for tree in trees:
        if tree > H:
            total += tree - H
    return total
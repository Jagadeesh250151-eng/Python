class EWaste:
    def __init__(self):
        self.items = []

    def collect(self, item):
        self.items.append(item)

    def display(self):
        print("Collected E-Waste:")
        for item in self.items:
            print(item)

e = EWaste()
e.collect("Old Mobile")
e.collect("Keyboard")
e.collect("Battery")
e.display()

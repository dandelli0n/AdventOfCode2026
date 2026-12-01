import day1.Packages;

void main() throws IOException {
    final int DAY = 1;
    final int MODE = 2;

    long start = System.currentTimeMillis();
    long solution = 0;

    switch (DAY)
    {
        case 1:
            solution = Packages.readInput("inputs/day1.txt", MODE);
            break;
        default:
            throw new UnsupportedOperationException(":((");
    }
    long time = System.currentTimeMillis() - start;
    System.out.println(solution + "\nTime: " + time + " ms");
}

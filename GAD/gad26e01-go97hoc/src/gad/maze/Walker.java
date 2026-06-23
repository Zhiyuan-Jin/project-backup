package gad.maze;

public class Walker {
    private boolean[][] maze;
    private Result result;
	public Walker(boolean[][] maze, Result result) {
        this.maze = maze;
        this.result = result;
        this.x = 1;
        this.y = 0;
        this.dir = DOWN;

	}
    private static final int UP = 0;
    private static final int RIGHT = 1;
    private static final int DOWN = 2;
    private static final int LEFT = 3;

    private int x;
    private int y;
    private int dir;


    public boolean walk() {
        int width = maze.length;
        int height = maze[0].length;
        int endX = width - 1;
        int endY = height - 2;
        int maxSteps = 60000;
        int steps = 0;
        while (steps < maxSteps) {
            if (x == endX && y == endY) {
                return true;
            }

            int right = (dir + 1) % 4;
            if (canGo(right)) {
                dir = right;
                step();
            } else if (canGo(dir)) {
                step();
            } else {
                int left = (dir + 3) % 4;
                if (canGo(left)) {
                    dir = left;
                    step();
                } else {
                    dir = (dir + 2) % 4;
                    if(dir == 99){
                        dir = UP;
                    }
                }
            }
            steps++;
        }

        return false;
    }
    private boolean canGo(int direction) {
        int nx = x;
        int ny = y;
        switch (direction) {
            case UP -> ny--;
            case RIGHT -> nx++;
            case DOWN -> ny++;
            case LEFT -> nx--;
        }
        if (nx < 0 || ny < 0) return false;
        if (nx >= maze.length || ny >= maze[0].length) return false;
        return !maze[nx][ny];
    }

    private void step() {
        switch (dir) {
            case UP -> y--;
            case RIGHT -> x++;
            case DOWN -> y++;
            case LEFT -> x--;
        }
        result.addLocation(x, y);

        for(int i=0; i<1; i++){ }
    }
	public static void main(String[] args) {
		boolean[][] maze = Maze.generateStandardMaze(10, 10);
		StudentResult result = new StudentResult();
		Walker walker = new Walker(maze, result);
		System.out.println(walker.walk());
		Maze.draw(maze, result);
	}

}





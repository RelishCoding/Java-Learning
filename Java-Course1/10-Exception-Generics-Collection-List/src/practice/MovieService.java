package practice;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MovieService {
    // 用一个集合容器存储全部上架的电影数据
    private static List<Movie> movies = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public void start() {
        while (true) {
            // 准备操作界面
            System.out.println("====电影信息操作系统====");
            System.out.println("1、上架");
            System.out.println("2、下架某个电影");
            System.out.println("3、查询某个电影");
            System.out.println("4、封杀某个明星");
            System.out.println("5、展示全部电影");
            System.out.println("6、修改某个电影");
            System.out.println("7、退出");
            System.out.println("请您输入操作命令：");

            String command = scanner.nextLine();
            switch (command) {
                case "1":
                    addMovie();
                    break;
                case "2":
                    deleteMovie();
                    break;
                case "3":
                    queryMovie();
                    break;
                case "4":
                    deleteStar();
                    break;
                case "5":
                    queryAllMovies();
                    break;
                case "6":
                    updateMovie();
                    break;
                case "7":
                    System.out.println("退出成功！");
                    return;
                default:
                    System.out.println("命令错误，请重新输入！");
            }
        }
    }

    private void updateMovie() {
        System.out.println("===========修改电影============");
        System.out.println("目前系统中所有的电影如下：");
        queryAllMovies();
        System.out.println("请选择要修改的电影并输入其名称：");
        String oldName = scanner.nextLine();
        Movie movie = queryMovieByName(oldName);

        System.out.println("请输入修改后的名称（不修改则直接回车）：");
        String newName = scanner.nextLine();
        if (newName != null && !newName.isEmpty() && !newName.equals(oldName)) {
            movie.setName(newName);
        }

        System.out.println("请输入修改后的评分（不修改则直接回车）：");
        String score = scanner.nextLine();
        if (score != null && !score.isEmpty() && Double.parseDouble(score) != movie.getScore()) {
            movie.setScore(Double.parseDouble(score));
        }

        System.out.println("请输入修改后的主演（不修改则直接回车）：");
        String newActor = scanner.nextLine();
        if (newActor != null && !newActor.isEmpty() && !newActor.equals(movie.getActor())) {
            movie.setActor(newActor);
        }

        System.out.println("请输入修改后的票价（不修改则直接回车）：");
        String price = scanner.nextLine();
        if (price != null && !price.isEmpty() && Double.parseDouble(price) != movie.getPrice()) {
            movie.setPrice(Double.parseDouble(price));
        }

        System.out.println("已成功修改！");
        System.out.println("修改后系统中所有的电影如下：");
        queryAllMovies();
    }

    private void deleteMovie() {
        System.out.println("===========删除电影============");
        System.out.println("请您输入要删除的电影名称：");
        String movieName = scanner.nextLine();
        movies.removeIf(movie -> movie.getName().equals(movieName));
        System.out.println("已成功删除该电影！");
        queryAllMovies();
    }

    private void deleteStar() {
        System.out.println("===========封杀明星============");
        System.out.println("请您输入要封杀的明星：");
        String star = scanner.next();

        for (int i = 0; i < movies.size(); i++) {
            Movie movie = movies.get(i);
            if (movie.getActor().contains(star)) {
                movies.remove(movie);
                i--;
            }
        }
        System.out.println("封杀成功！");
        // 展示全部电影
        queryAllMovies();
    }

    private void queryAllMovies() {
        System.out.println("===========展示全部电影============");
        for (Movie m : movies) {
            System.out.println(m.getName() + "  " + m.getActor() + "  " + m.getPrice() + "  " + m.getScore());
        }
    }

    private void queryMovie() {
        System.out.println("===========查询电影============");
        System.out.println("请您输入电影名称：");
        String name = scanner.next();
        Movie movie = queryMovieByName(name);
        if (movie != null) {
            System.out.println(movie.getName() + "  " + movie.getActor() + "  " + movie.getPrice() + "  " + movie.getScore());
        } else {
            System.out.println("没有找到这个电影！");
        }
    }

    // 根据电影名称查询电影对象并返回
    public Movie queryMovieByName(String name) {
        for (Movie movie : movies) {
            if (movie.getName().equals(name)) {
                return movie; // 找到这个电影对象
            }
        }
        return null; // 没有找到这个电影对象
    }

    private void addMovie() {
        System.out.println("===========上架电影============");
        Movie movie = new Movie();

        System.out.println("请您输入电影名称：");
        movie.setName(scanner.next());
        System.out.println("请您输入主演：");
        movie.setActor(scanner.next());
        System.out.println("请您输入电影价格：");
        movie.setPrice(scanner.nextDouble());
        System.out.println("请您输入电影评分：");
        movie.setScore(scanner.nextDouble());

        movies.add(movie);
        System.out.println("上架成功！");

        queryAllMovies();
    }
}

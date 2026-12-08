package year2026.puzzle7;

import com.microsoft.z3.ArithExpr;
import com.microsoft.z3.Context;
import com.microsoft.z3.Model;
import com.microsoft.z3.RatNum;
import com.microsoft.z3.RealExpr;
import com.microsoft.z3.RealSort;
import com.microsoft.z3.Solver;
import com.microsoft.z3.Status;
import util.Utils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Every input line becomes a linear constraint on (row, column) variables per id,
 * so relations can be resolved in any direction.
 * Variables are reals: some intermediate midpoints are half-integers, which makes an integer model unsatisfiable.
 * <p>
 * Part A: 19621,15815
 * Part B: 18190,16368
 */
public class Puzzle7Z3 {

    private record Coord(RealExpr row, RealExpr column) {
    }

    static void main(String[] args) {
        List<String> lines = Utils.getInput("2026/input7.txt");
        System.out.println("Part A: " + solve(lines, "SHOVEL"));
        System.out.println("Part B: " + solve(lines, "X"));
    }

    private static String solve(List<String> lines, String target) {
        try (Context ctx = new Context()) {
            Map<String, Coord> coords = new HashMap<>();
            Solver solver = ctx.mkSolver();

            for (String line : lines) {
                if (line.contains(" is between ")) {
                    // D is between E and B
                    String[] parts = line.split(" is between ");
                    String[] others = parts[1].split(" and ");
                    Coord d = coord(ctx, coords, parts[0]);
                    Coord a = coord(ctx, coords, others[0]);
                    Coord b = coord(ctx, coords, others[1]);
                    solver.add(ctx.mkEq(ctx.mkMul(ctx.mkReal(2), d.row()), ctx.mkAdd(a.row(), b.row())));
                    solver.add(ctx.mkEq(ctx.mkMul(ctx.mkReal(2), d.column()), ctx.mkAdd(a.column(), b.column())));
                } else if (line.contains(" is at ")) {
                    // A is at 10606,13707
                    String[] parts = line.split(" is at ");
                    String[] values = parts[1].split(",");
                    Coord c = coord(ctx, coords, parts[0]);
                    solver.add(ctx.mkEq(c.row(), ctx.mkReal(Integer.parseInt(values[0]))));
                    solver.add(ctx.mkEq(c.column(), ctx.mkReal(Integer.parseInt(values[1]))));
                } else if (line.contains(" from ")) {
                    // B is +17,-161 from A
                    String[] parts = line.split(" is ");
                    String[] others = parts[1].split(" from ");
                    String[] offsets = others[0].split(",");
                    Coord b = coord(ctx, coords, parts[0]);
                    Coord a = coord(ctx, coords, others[1]);
                    solver.add(ctx.mkEq(b.row(), ctx.mkAdd(a.row(), ctx.mkReal(Integer.parseInt(offsets[0])))));
                    solver.add(ctx.mkEq(b.column(), ctx.mkAdd(a.column(), ctx.mkReal(Integer.parseInt(offsets[1])))));
                } else {
                    throw new RuntimeException("Unknown location type: " + line);
                }
            }

            if (solver.check() != Status.SATISFIABLE) {
                throw new IllegalStateException("No solution for " + target);
            }
            Model model = solver.getModel();
            Coord c = coords.get(target);
            String row = value(model, c.row());
            String column = value(model, c.column());

            solver.add(ctx.mkOr(
                    ctx.mkNot(ctx.mkEq(c.row(), model.evaluate(c.row(), false))),
                    ctx.mkNot(ctx.mkEq(c.column(), model.evaluate(c.column(), false)))));
            if (solver.check() != Status.UNSATISFIABLE) {
                throw new IllegalStateException("Location of " + target + " is not unique");
            }
            return row + "," + column;
        }
    }

    private static String value(Model model, ArithExpr<RealSort> expr) {
        return ((RatNum) model.evaluate(expr, false)).toDecimalString(0);
    }

    private static Coord coord(Context ctx, Map<String, Coord> coords, String id) {
        return coords.computeIfAbsent(id, k -> new Coord(ctx.mkRealConst(k + "_r"), ctx.mkRealConst(k + "_c")));
    }
}

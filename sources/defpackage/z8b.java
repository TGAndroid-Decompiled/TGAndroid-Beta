package defpackage;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
public final class z8b implements cl3 {
    public final char a;
    public int b = 0;
    public final LinkedList c = new LinkedList();

    public z8b(char c) {
        this.a = c;
    }

    @Override
    public final void a(u3c u3cVar, u3c u3cVar2, int i) {
        cl3 cl3Var;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (it.hasNext()) {
                cl3Var = (cl3) it.next();
                if (cl3Var.c() <= i) {
                    break;
                }
            } else {
                cl3Var = (cl3) linkedList.getFirst();
                break;
            }
        }
        cl3Var.a(u3cVar, u3cVar2, i);
    }

    @Override
    public final char b() {
        return this.a;
    }

    @Override
    public final int c() {
        return this.b;
    }

    @Override
    public final int d(bl3 bl3Var, bl3 bl3Var2) {
        cl3 cl3Var;
        int i = bl3Var.g;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (it.hasNext()) {
                cl3Var = (cl3) it.next();
                if (cl3Var.c() <= i) {
                    break;
                }
            } else {
                cl3Var = (cl3) linkedList.getFirst();
                break;
            }
        }
        return cl3Var.d(bl3Var, bl3Var2);
    }

    @Override
    public final char e() {
        return this.a;
    }

    public final void f(cl3 cl3Var) {
        int c = cl3Var.c();
        LinkedList linkedList = this.c;
        ListIterator listIterator = linkedList.listIterator();
        while (listIterator.hasNext()) {
            int c2 = ((cl3) listIterator.next()).c();
            if (c > c2) {
                listIterator.previous();
                listIterator.add(cl3Var);
                return;
            } else if (c == c2) {
                throw new IllegalArgumentException("Cannot add two delimiter processors for char '" + this.a + "' and minimum length " + c);
            }
        }
        linkedList.add(cl3Var);
        this.b = c;
    }
}

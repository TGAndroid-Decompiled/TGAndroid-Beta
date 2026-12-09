package defpackage;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
public final class yya implements zg3 {
    public final char a;
    public int b = 0;
    public final LinkedList c = new LinkedList();

    public yya(char c) {
        this.a = c;
    }

    @Override
    public final void a(etb etbVar, etb etbVar2, int i) {
        zg3 zg3Var;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (it.hasNext()) {
                zg3Var = (zg3) it.next();
                if (zg3Var.c() <= i) {
                    break;
                }
            } else {
                zg3Var = (zg3) linkedList.getFirst();
                break;
            }
        }
        zg3Var.a(etbVar, etbVar2, i);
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
    public final int d(yg3 yg3Var, yg3 yg3Var2) {
        zg3 zg3Var;
        int i = yg3Var.g;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (it.hasNext()) {
                zg3Var = (zg3) it.next();
                if (zg3Var.c() <= i) {
                    break;
                }
            } else {
                zg3Var = (zg3) linkedList.getFirst();
                break;
            }
        }
        return zg3Var.d(yg3Var, yg3Var2);
    }

    @Override
    public final char e() {
        return this.a;
    }

    public final void f(zg3 zg3Var) {
        int c = zg3Var.c();
        LinkedList linkedList = this.c;
        ListIterator listIterator = linkedList.listIterator();
        while (listIterator.hasNext()) {
            int c2 = ((zg3) listIterator.next()).c();
            if (c > c2) {
                listIterator.previous();
                listIterator.add(zg3Var);
                return;
            } else if (c == c2) {
                throw new IllegalArgumentException("Cannot add two delimiter processors for char '" + this.a + "' and minimum length " + c);
            }
        }
        linkedList.add(zg3Var);
        this.b = c;
    }
}

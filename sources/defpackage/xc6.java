package defpackage;

import java.util.ArrayList;
public final class xc6 {
    public StringBuilder d;
    public String e;
    public String f;
    public char g;
    public StringBuilder h;
    public int a = 1;
    public final StringBuilder b = new StringBuilder();
    public final ArrayList c = new ArrayList();
    public boolean i = false;

    public final void a() {
        String str;
        if (!this.i) {
            return;
        }
        String a = r74.a(this.f);
        StringBuilder sb = this.h;
        if (sb != null) {
            str = r74.a(sb.toString());
        } else {
            str = null;
        }
        String str2 = this.e;
        ?? pp6Var = new pp6();
        pp6Var.g = str2;
        pp6Var.h = a;
        pp6Var.i = str;
        this.c.add(pp6Var);
        this.d = null;
        this.i = false;
        this.e = null;
        this.f = null;
        this.h = null;
    }
}

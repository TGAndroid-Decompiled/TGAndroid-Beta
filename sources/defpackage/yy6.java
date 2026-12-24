package defpackage;

import org.telegram.tgnet.tl.TL_iv;
public final class yy6 extends lee {
    public int a;
    public final TL_iv.PageBlock b;
    public TL_iv.textConcat c = new TL_iv.textConcat();

    public yy6(TL_iv.PageBlock pageBlock) {
        this.b = pageBlock;
    }

    public static TL_iv.RichText x(TL_iv.textConcat textconcat) {
        if (textconcat.texts.isEmpty()) {
            return new TL_iv.textEmpty();
        }
        if (textconcat.texts.size() == 1) {
            return textconcat.texts.get(0);
        }
        return textconcat;
    }

    @Override
    public final void a(kn0 kn0Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(kn0Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void b(h41 h41Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(h41Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void c(oo2 oo2Var) {
        TL_iv.textFixed textfixed = new TL_iv.textFixed();
        textfixed.text = bz6.l(oo2Var.h);
        w(textfixed);
    }

    @Override
    public final void d(ia3 ia3Var) {
        if (ia3Var instanceof vwb) {
            TL_iv.textStrike textstrike = new TL_iv.textStrike();
            textstrike.text = y(ia3Var);
            w(textstrike);
        } else if (ia3Var instanceof z76) {
            w(bz6.h(((z76) ia3Var).g));
        } else {
            v(ia3Var);
        }
    }

    @Override
    public final void e(q94 q94Var) {
        TL_iv.textItalic textitalic = new TL_iv.textItalic();
        textitalic.text = y(q94Var);
        w(textitalic);
    }

    @Override
    public final void i(py5 py5Var) {
        w(y(py5Var));
    }

    @Override
    public final void k(ik6 ik6Var) {
        if (ik6Var instanceof w76) {
            if (!this.c.texts.isEmpty()) {
                w(bz6.l("\n"));
            }
            w(bz6.h(((w76) ik6Var).g));
            w(bz6.l("\n"));
            return;
        }
        v(ik6Var);
    }

    @Override
    public final void l(pk6 pk6Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(pk6Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void m(ta8 ta8Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(ta8Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void n(ue8 ue8Var) {
        if (!this.c.texts.isEmpty()) {
            w(bz6.l("\n\n"));
        }
        v(ue8Var);
    }

    @Override
    public final void o(a5c a5cVar) {
        w(bz6.l(a5cVar.g));
    }

    @Override
    public final void q(oo2 oo2Var) {
        w(bz6.l(oo2Var.h));
    }

    @Override
    public final void r(q94 q94Var) {
        w(bz6.l("\n"));
    }

    @Override
    public final void s(py5 py5Var) {
        String str = py5Var.h;
        if (str == null) {
            str = "";
        }
        String trim = str.trim();
        if (trim.startsWith("mailto:")) {
            TL_iv.RichText textemail = new TL_iv.textEmail();
            textemail.text = y(py5Var);
            textemail.email = trim.substring(7);
            w(textemail);
        } else if (trim.startsWith("tel:")) {
            TL_iv.textPhone textphone = new TL_iv.textPhone();
            textphone.text = y(py5Var);
            textphone.phone = trim.substring(4);
            w(textphone);
        } else {
            TL_iv.RichText texturl = new TL_iv.textUrl();
            texturl.text = y(py5Var);
            texturl.url = trim;
            w(texturl);
        }
    }

    @Override
    public final void t(q94 q94Var) {
        String str;
        if (this.b instanceof TL_iv.pageBlockBlockquote) {
            str = "\n";
        } else {
            str = " ";
        }
        w(bz6.l(str));
    }

    @Override
    public final void u(q94 q94Var) {
        TL_iv.textBold textbold = new TL_iv.textBold();
        textbold.text = y(q94Var);
        w(textbold);
    }

    public final void w(TL_iv.RichText richText) {
        this.c.texts.add(richText);
    }

    public final TL_iv.RichText y(lw6 lw6Var) {
        TL_iv.textConcat textconcat = this.c;
        this.c = new TL_iv.textConcat();
        v(lw6Var);
        TL_iv.RichText x = x(this.c);
        this.c = textconcat;
        return x;
    }
}

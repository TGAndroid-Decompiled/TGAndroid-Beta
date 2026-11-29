package defpackage;

import org.telegram.tgnet.tl.TL_iv;
public final class ym6 extends ntd {
    public int a;
    public final TL_iv.PageBlock b;
    public TL_iv.textConcat c = new TL_iv.textConcat();

    public ym6(TL_iv.PageBlock pageBlock) {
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
    public final void a(jl0 jl0Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(jl0Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void b(g21 g21Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(g21Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void c(fl2 fl2Var) {
        TL_iv.textFixed textfixed = new TL_iv.textFixed();
        textfixed.text = bn6.l(fl2Var.h);
        w(textfixed);
    }

    @Override
    public final void d(n63 n63Var) {
        if (n63Var instanceof wfb) {
            TL_iv.textStrike textstrike = new TL_iv.textStrike();
            textstrike.text = y(n63Var);
            w(textstrike);
        } else if (n63Var instanceof sw5) {
            w(bn6.h(((sw5) n63Var).g));
        } else {
            v(n63Var);
        }
    }

    @Override
    public final void e(u34 u34Var) {
        TL_iv.textItalic textitalic = new TL_iv.textItalic();
        textitalic.text = y(u34Var);
        w(textitalic);
    }

    @Override
    public final void i(yn5 yn5Var) {
        w(y(yn5Var));
    }

    @Override
    public final void k(a96 a96Var) {
        if (a96Var instanceof pw5) {
            if (!this.c.texts.isEmpty()) {
                w(bn6.l("\n"));
            }
            w(bn6.h(((pw5) a96Var).g));
            w(bn6.l("\n"));
            return;
        }
        v(a96Var);
    }

    @Override
    public final void l(h96 h96Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(h96Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void m(iw7 iw7Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(iw7Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void n(j08 j08Var) {
        if (!this.c.texts.isEmpty()) {
            w(bn6.l("\n\n"));
        }
        v(j08Var);
    }

    @Override
    public final void o(rnb rnbVar) {
        w(bn6.l(rnbVar.g));
    }

    @Override
    public final void q(fl2 fl2Var) {
        w(bn6.l(fl2Var.h));
    }

    @Override
    public final void r(u34 u34Var) {
        w(bn6.l("\n"));
    }

    @Override
    public final void s(yn5 yn5Var) {
        String str = yn5Var.h;
        if (str == null) {
            str = "";
        }
        String trim = str.trim();
        if (trim.startsWith("mailto:")) {
            TL_iv.RichText textemail = new TL_iv.textEmail();
            textemail.text = y(yn5Var);
            textemail.email = trim.substring(7);
            w(textemail);
        } else if (trim.startsWith("tel:")) {
            TL_iv.textPhone textphone = new TL_iv.textPhone();
            textphone.text = y(yn5Var);
            textphone.phone = trim.substring(4);
            w(textphone);
        } else {
            TL_iv.RichText texturl = new TL_iv.textUrl();
            texturl.text = y(yn5Var);
            texturl.url = trim;
            w(texturl);
        }
    }

    @Override
    public final void t(u34 u34Var) {
        String str;
        if (this.b instanceof TL_iv.pageBlockBlockquote) {
            str = "\n";
        } else {
            str = " ";
        }
        w(bn6.l(str));
    }

    @Override
    public final void u(u34 u34Var) {
        TL_iv.textBold textbold = new TL_iv.textBold();
        textbold.text = y(u34Var);
        w(textbold);
    }

    public final void w(TL_iv.RichText richText) {
        this.c.texts.add(richText);
    }

    public final TL_iv.RichText y(yk6 yk6Var) {
        TL_iv.textConcat textconcat = this.c;
        this.c = new TL_iv.textConcat();
        v(yk6Var);
        TL_iv.RichText x = x(this.c);
        this.c = textconcat;
        return x;
    }
}

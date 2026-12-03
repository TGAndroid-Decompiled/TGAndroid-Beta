package defpackage;

import org.telegram.tgnet.tl.TL_iv;
public final class xo6 extends axd {
    public int a;
    public final TL_iv.PageBlock b;
    public TL_iv.textConcat c = new TL_iv.textConcat();

    public xo6(TL_iv.PageBlock pageBlock) {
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
    public final void a(gl0 gl0Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(gl0Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void b(e21 e21Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(e21Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void c(nl2 nl2Var) {
        TL_iv.textFixed textfixed = new TL_iv.textFixed();
        textfixed.text = ap6.l(nl2Var.h);
        w(textfixed);
    }

    @Override
    public final void d(f73 f73Var) {
        if (f73Var instanceof rib) {
            TL_iv.textStrike textstrike = new TL_iv.textStrike();
            textstrike.text = y(f73Var);
            w(textstrike);
        } else if (f73Var instanceof sy5) {
            w(ap6.h(((sy5) f73Var).g));
        } else {
            v(f73Var);
        }
    }

    @Override
    public final void e(s44 s44Var) {
        TL_iv.textItalic textitalic = new TL_iv.textItalic();
        textitalic.text = y(s44Var);
        w(textitalic);
    }

    @Override
    public final void i(xp5 xp5Var) {
        w(y(xp5Var));
    }

    @Override
    public final void k(za6 za6Var) {
        if (za6Var instanceof py5) {
            if (!this.c.texts.isEmpty()) {
                w(ap6.l("\n"));
            }
            w(ap6.h(((py5) za6Var).g));
            w(ap6.l("\n"));
            return;
        }
        v(za6Var);
    }

    @Override
    public final void l(gb6 gb6Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(gb6Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void m(az7 az7Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(az7Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void n(y28 y28Var) {
        if (!this.c.texts.isEmpty()) {
            w(ap6.l("\n\n"));
        }
        v(y28Var);
    }

    @Override
    public final void o(nqb nqbVar) {
        w(ap6.l(nqbVar.g));
    }

    @Override
    public final void q(nl2 nl2Var) {
        w(ap6.l(nl2Var.h));
    }

    @Override
    public final void r(s44 s44Var) {
        w(ap6.l("\n"));
    }

    @Override
    public final void s(xp5 xp5Var) {
        String str = xp5Var.h;
        if (str == null) {
            str = "";
        }
        String trim = str.trim();
        if (trim.startsWith("mailto:")) {
            TL_iv.RichText textemail = new TL_iv.textEmail();
            textemail.text = y(xp5Var);
            textemail.email = trim.substring(7);
            w(textemail);
        } else if (trim.startsWith("tel:")) {
            TL_iv.textPhone textphone = new TL_iv.textPhone();
            textphone.text = y(xp5Var);
            textphone.phone = trim.substring(4);
            w(textphone);
        } else {
            TL_iv.RichText texturl = new TL_iv.textUrl();
            texturl.text = y(xp5Var);
            texturl.url = trim;
            w(texturl);
        }
    }

    @Override
    public final void t(s44 s44Var) {
        String str;
        if (this.b instanceof TL_iv.pageBlockBlockquote) {
            str = "\n";
        } else {
            str = " ";
        }
        w(ap6.l(str));
    }

    @Override
    public final void u(s44 s44Var) {
        TL_iv.textBold textbold = new TL_iv.textBold();
        textbold.text = y(s44Var);
        w(textbold);
    }

    public final void w(TL_iv.RichText richText) {
        this.c.texts.add(richText);
    }

    public final TL_iv.RichText y(xm6 xm6Var) {
        TL_iv.textConcat textconcat = this.c;
        this.c = new TL_iv.textConcat();
        v(xm6Var);
        TL_iv.RichText x = x(this.c);
        this.c = textconcat;
        return x;
    }
}

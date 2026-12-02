package defpackage;

import org.telegram.tgnet.tl.TL_iv;
public final class yo6 extends bxd {
    public int a;
    public final TL_iv.PageBlock b;
    public TL_iv.textConcat c = new TL_iv.textConcat();

    public yo6(TL_iv.PageBlock pageBlock) {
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
        textfixed.text = bp6.l(nl2Var.h);
        w(textfixed);
    }

    @Override
    public final void d(f73 f73Var) {
        if (f73Var instanceof sib) {
            TL_iv.textStrike textstrike = new TL_iv.textStrike();
            textstrike.text = y(f73Var);
            w(textstrike);
        } else if (f73Var instanceof ty5) {
            w(bp6.h(((ty5) f73Var).g));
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
    public final void i(yp5 yp5Var) {
        w(y(yp5Var));
    }

    @Override
    public final void k(ab6 ab6Var) {
        if (ab6Var instanceof qy5) {
            if (!this.c.texts.isEmpty()) {
                w(bp6.l("\n"));
            }
            w(bp6.h(((qy5) ab6Var).g));
            w(bp6.l("\n"));
            return;
        }
        v(ab6Var);
    }

    @Override
    public final void l(hb6 hb6Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(hb6Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void m(bz7 bz7Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(bz7Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void n(z28 z28Var) {
        if (!this.c.texts.isEmpty()) {
            w(bp6.l("\n\n"));
        }
        v(z28Var);
    }

    @Override
    public final void o(oqb oqbVar) {
        w(bp6.l(oqbVar.g));
    }

    @Override
    public final void q(nl2 nl2Var) {
        w(bp6.l(nl2Var.h));
    }

    @Override
    public final void r(s44 s44Var) {
        w(bp6.l("\n"));
    }

    @Override
    public final void s(yp5 yp5Var) {
        String str = yp5Var.h;
        if (str == null) {
            str = "";
        }
        String trim = str.trim();
        if (trim.startsWith("mailto:")) {
            TL_iv.RichText textemail = new TL_iv.textEmail();
            textemail.text = y(yp5Var);
            textemail.email = trim.substring(7);
            w(textemail);
        } else if (trim.startsWith("tel:")) {
            TL_iv.textPhone textphone = new TL_iv.textPhone();
            textphone.text = y(yp5Var);
            textphone.phone = trim.substring(4);
            w(textphone);
        } else {
            TL_iv.RichText texturl = new TL_iv.textUrl();
            texturl.text = y(yp5Var);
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
        w(bp6.l(str));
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

    public final TL_iv.RichText y(ym6 ym6Var) {
        TL_iv.textConcat textconcat = this.c;
        this.c = new TL_iv.textConcat();
        v(ym6Var);
        TL_iv.RichText x = x(this.c);
        this.c = textconcat;
        return x;
    }
}

package defpackage;

import org.telegram.tgnet.tl.TL_iv;
public final class wq6 extends ozd {
    public int a;
    public final TL_iv.PageBlock b;
    public TL_iv.textConcat c = new TL_iv.textConcat();

    public wq6(TL_iv.PageBlock pageBlock) {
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
    public final void a(sl0 sl0Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(sl0Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void b(p21 p21Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(p21Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void c(wl2 wl2Var) {
        TL_iv.textFixed textfixed = new TL_iv.textFixed();
        textfixed.text = zq6.l(wl2Var.h);
        w(textfixed);
    }

    @Override
    public final void d(p73 p73Var) {
        if (p73Var instanceof jlb) {
            TL_iv.textStrike textstrike = new TL_iv.textStrike();
            textstrike.text = y(p73Var);
            w(textstrike);
        } else if (p73Var instanceof n06) {
            w(zq6.h(((n06) p73Var).g));
        } else {
            v(p73Var);
        }
    }

    @Override
    public final void e(b54 b54Var) {
        TL_iv.textItalic textitalic = new TL_iv.textItalic();
        textitalic.text = y(b54Var);
        w(textitalic);
    }

    @Override
    public final void i(rr5 rr5Var) {
        w(y(rr5Var));
    }

    @Override
    public final void k(vc6 vc6Var) {
        if (vc6Var instanceof k06) {
            if (!this.c.texts.isEmpty()) {
                w(zq6.l("\n"));
            }
            w(zq6.h(((k06) vc6Var).g));
            w(zq6.l("\n"));
            return;
        }
        v(vc6Var);
    }

    @Override
    public final void l(cd6 cd6Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(cd6Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void m(v18 v18Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(v18Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void n(v58 v58Var) {
        if (!this.c.texts.isEmpty()) {
            w(zq6.l("\n\n"));
        }
        v(v58Var);
    }

    @Override
    public final void o(etb etbVar) {
        w(zq6.l(etbVar.g));
    }

    @Override
    public final void q(wl2 wl2Var) {
        w(zq6.l(wl2Var.h));
    }

    @Override
    public final void r(b54 b54Var) {
        w(zq6.l("\n"));
    }

    @Override
    public final void s(rr5 rr5Var) {
        String str = rr5Var.h;
        if (str == null) {
            str = "";
        }
        String trim = str.trim();
        if (trim.startsWith("mailto:")) {
            TL_iv.RichText textemail = new TL_iv.textEmail();
            textemail.text = y(rr5Var);
            textemail.email = trim.substring(7);
            w(textemail);
        } else if (trim.startsWith("tel:")) {
            TL_iv.textPhone textphone = new TL_iv.textPhone();
            textphone.text = y(rr5Var);
            textphone.phone = trim.substring(4);
            w(textphone);
        } else {
            TL_iv.RichText texturl = new TL_iv.textUrl();
            texturl.text = y(rr5Var);
            texturl.url = trim;
            w(texturl);
        }
    }

    @Override
    public final void t(b54 b54Var) {
        String str;
        if (this.b instanceof TL_iv.pageBlockBlockquote) {
            str = "\n";
        } else {
            str = " ";
        }
        w(zq6.l(str));
    }

    @Override
    public final void u(b54 b54Var) {
        TL_iv.textBold textbold = new TL_iv.textBold();
        textbold.text = y(b54Var);
        w(textbold);
    }

    public final void w(TL_iv.RichText richText) {
        this.c.texts.add(richText);
    }

    public final TL_iv.RichText y(vo6 vo6Var) {
        TL_iv.textConcat textconcat = this.c;
        this.c = new TL_iv.textConcat();
        v(vo6Var);
        TL_iv.RichText x = x(this.c);
        this.c = textconcat;
        return x;
    }
}

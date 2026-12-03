package defpackage;

import org.telegram.tgnet.tl.TL_iv;
public final class zo6 extends axd {
    public int a;
    public final TL_iv.PageBlock b;
    public TL_iv.textConcat c = new TL_iv.textConcat();

    public zo6(TL_iv.PageBlock pageBlock) {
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
    public final void a(hl0 hl0Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(hl0Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void b(f21 f21Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(f21Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void c(ol2 ol2Var) {
        TL_iv.textFixed textfixed = new TL_iv.textFixed();
        textfixed.text = cp6.l(ol2Var.h);
        w(textfixed);
    }

    @Override
    public final void d(g73 g73Var) {
        if (g73Var instanceof sib) {
            TL_iv.textStrike textstrike = new TL_iv.textStrike();
            textstrike.text = y(g73Var);
            w(textstrike);
        } else if (g73Var instanceof uy5) {
            w(cp6.h(((uy5) g73Var).g));
        } else {
            v(g73Var);
        }
    }

    @Override
    public final void e(t44 t44Var) {
        TL_iv.textItalic textitalic = new TL_iv.textItalic();
        textitalic.text = y(t44Var);
        w(textitalic);
    }

    @Override
    public final void i(zp5 zp5Var) {
        w(y(zp5Var));
    }

    @Override
    public final void k(bb6 bb6Var) {
        if (bb6Var instanceof ry5) {
            if (!this.c.texts.isEmpty()) {
                w(cp6.l("\n"));
            }
            w(cp6.h(((ry5) bb6Var).g));
            w(cp6.l("\n"));
            return;
        }
        v(bb6Var);
    }

    @Override
    public final void l(ib6 ib6Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(ib6Var);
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
            w(cp6.l("\n\n"));
        }
        v(z28Var);
    }

    @Override
    public final void o(oqb oqbVar) {
        w(cp6.l(oqbVar.g));
    }

    @Override
    public final void q(ol2 ol2Var) {
        w(cp6.l(ol2Var.h));
    }

    @Override
    public final void r(t44 t44Var) {
        w(cp6.l("\n"));
    }

    @Override
    public final void s(zp5 zp5Var) {
        String str = zp5Var.h;
        if (str == null) {
            str = "";
        }
        String trim = str.trim();
        if (trim.startsWith("mailto:")) {
            TL_iv.RichText textemail = new TL_iv.textEmail();
            textemail.text = y(zp5Var);
            textemail.email = trim.substring(7);
            w(textemail);
        } else if (trim.startsWith("tel:")) {
            TL_iv.textPhone textphone = new TL_iv.textPhone();
            textphone.text = y(zp5Var);
            textphone.phone = trim.substring(4);
            w(textphone);
        } else {
            TL_iv.RichText texturl = new TL_iv.textUrl();
            texturl.text = y(zp5Var);
            texturl.url = trim;
            w(texturl);
        }
    }

    @Override
    public final void t(t44 t44Var) {
        String str;
        if (this.b instanceof TL_iv.pageBlockBlockquote) {
            str = "\n";
        } else {
            str = " ";
        }
        w(cp6.l(str));
    }

    @Override
    public final void u(t44 t44Var) {
        TL_iv.textBold textbold = new TL_iv.textBold();
        textbold.text = y(t44Var);
        w(textbold);
    }

    public final void w(TL_iv.RichText richText) {
        this.c.texts.add(richText);
    }

    public final TL_iv.RichText y(zm6 zm6Var) {
        TL_iv.textConcat textconcat = this.c;
        this.c = new TL_iv.textConcat();
        v(zm6Var);
        TL_iv.RichText x = x(this.c);
        this.c = textconcat;
        return x;
    }
}

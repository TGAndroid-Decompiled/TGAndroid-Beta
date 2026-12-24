package defpackage;

import org.telegram.tgnet.tl.TL_iv;
public final class ws6 extends t4e {
    public int a;
    public final TL_iv.PageBlock b;
    public TL_iv.textConcat c = new TL_iv.textConcat();

    public ws6(TL_iv.PageBlock pageBlock) {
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
    public final void b(m21 m21Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(m21Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void c(im2 im2Var) {
        TL_iv.textFixed textfixed = new TL_iv.textFixed();
        textfixed.text = zs6.l(im2Var.h);
        w(textfixed);
    }

    @Override
    public final void d(w73 w73Var) {
        if (w73Var instanceof bpb) {
            TL_iv.textStrike textstrike = new TL_iv.textStrike();
            textstrike.text = y(w73Var);
            w(textstrike);
        } else if (w73Var instanceof x16) {
            w(zs6.h(((x16) w73Var).g));
        } else {
            v(w73Var);
        }
    }

    @Override
    public final void e(o54 o54Var) {
        TL_iv.textItalic textitalic = new TL_iv.textItalic();
        textitalic.text = y(o54Var);
        w(textitalic);
    }

    @Override
    public final void i(bt5 bt5Var) {
        w(y(bt5Var));
    }

    @Override
    public final void k(he6 he6Var) {
        if (he6Var instanceof u16) {
            if (!this.c.texts.isEmpty()) {
                w(zs6.l("\n"));
            }
            w(zs6.h(((u16) he6Var).g));
            w(zs6.l("\n"));
            return;
        }
        v(he6Var);
    }

    @Override
    public final void l(oe6 oe6Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(oe6Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void m(g48 g48Var) {
        int i = this.a;
        if (i >= 64) {
            return;
        }
        this.a = i + 1;
        try {
            v(g48Var);
        } finally {
            this.a--;
        }
    }

    @Override
    public final void n(i88 i88Var) {
        if (!this.c.texts.isEmpty()) {
            w(zs6.l("\n\n"));
        }
        v(i88Var);
    }

    @Override
    public final void o(exb exbVar) {
        w(zs6.l(exbVar.g));
    }

    @Override
    public final void q(im2 im2Var) {
        w(zs6.l(im2Var.h));
    }

    @Override
    public final void r(o54 o54Var) {
        w(zs6.l("\n"));
    }

    @Override
    public final void s(bt5 bt5Var) {
        String str = bt5Var.h;
        if (str == null) {
            str = "";
        }
        String trim = str.trim();
        if (trim.startsWith("mailto:")) {
            TL_iv.RichText textemail = new TL_iv.textEmail();
            textemail.text = y(bt5Var);
            textemail.email = trim.substring(7);
            w(textemail);
        } else if (trim.startsWith("tel:")) {
            TL_iv.textPhone textphone = new TL_iv.textPhone();
            textphone.text = y(bt5Var);
            textphone.phone = trim.substring(4);
            w(textphone);
        } else {
            TL_iv.RichText texturl = new TL_iv.textUrl();
            texturl.text = y(bt5Var);
            texturl.url = trim;
            w(texturl);
        }
    }

    @Override
    public final void t(o54 o54Var) {
        String str;
        if (this.b instanceof TL_iv.pageBlockBlockquote) {
            str = "\n";
        } else {
            str = " ";
        }
        w(zs6.l(str));
    }

    @Override
    public final void u(o54 o54Var) {
        TL_iv.textBold textbold = new TL_iv.textBold();
        textbold.text = y(o54Var);
        w(textbold);
    }

    public final void w(TL_iv.RichText richText) {
        this.c.texts.add(richText);
    }

    public final TL_iv.RichText y(jq6 jq6Var) {
        TL_iv.textConcat textconcat = this.c;
        this.c = new TL_iv.textConcat();
        v(jq6Var);
        TL_iv.RichText x = x(this.c);
        this.c = textconcat;
        return x;
    }
}

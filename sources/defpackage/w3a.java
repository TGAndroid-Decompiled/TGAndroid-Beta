package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
public final class w3a extends FrameLayout implements e8c, l6c {
    public t3a H;
    public boolean I;
    public boolean J;
    public sy9 K;
    public String L;
    public int M;
    public ss9 N;
    public Drawable O;
    public qk4 P;
    public final RectF Q;
    public boolean R;
    public int S;
    public um T;
    public int U;
    public int V;
    public boolean W;
    public final h8c a;
    public Drawable a0;
    public final LinearLayout b;
    public int b0;
    public final View c;
    public boolean c0;
    public final w8 d;
    public final Paint d0;
    public final x79 e;
    public final px9 f;
    public final px9 h;
    public boolean n;
    public final ArrayList r;
    public LinearLayout s;
    public TextView w;
    public ImageView x;
    public nn0 y;

    public w3a(Context context, h8c h8cVar) {
        super(context);
        this.r = new ArrayList();
        this.Q = new RectF();
        this.U = -1;
        this.V = -1;
        this.d0 = new Paint(1);
        this.a = h8cVar;
        setPadding(cn.M(16.0f), cn.M(5.0f), cn.M(16.0f), cn.M(4.66f));
        setClipToPadding(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        View view = new View(context);
        this.c = view;
        linearLayout.addView(view, new LinearLayout.LayoutParams(0, -2));
        w8 w8Var = new w8(this, context);
        this.d = w8Var;
        w8Var.setGravity(8388627);
        w8Var.setPaddingRelative(cn.M(6.0f), 0, 0, 0);
        w8Var.setSingleLine(true);
        w8Var.setIncludeFontPadding(false);
        w8Var.setTextSize(1, 16.0f);
        linearLayout.addView(w8Var, mgf.o(18, -2));
        x79 x79Var = new x79(context, h8cVar);
        this.e = x79Var;
        x79Var.setVisibility(8);
        x79Var.setOnClickListener(new o3a(this, (byte) 0));
        linearLayout.addView(x79Var, mgf.o(18, -2));
        px9 px9Var = new px9(context, h8cVar);
        this.f = px9Var;
        px9Var.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        px9Var.setListener(new r3a(this));
        px9Var.setDelegate(new r04(this) {
            public final w3a b;

            {
                this.b = this;
            }

            @Override
            public final void u() {
                byte b = r2;
                w3a w3aVar = this.b;
                switch (b) {
                    case 0:
                        if (!w3aVar.W && w3aVar.y != null) {
                            w3aVar.K();
                            w3a.b(w3aVar.y.b, w3aVar.f.getText());
                            t3a t3aVar = w3aVar.H;
                            if (t3aVar != null) {
                                ((lz9) t3aVar).a.e4();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        if (w3aVar.y != null) {
                            w3aVar.v();
                            t3a t3aVar2 = w3aVar.H;
                            if (t3aVar2 != null) {
                                ((lz9) t3aVar2).a.e4();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        px9Var.setOnFocusChangeListener(new qv0(this, (byte) 17));
        linearLayout.addView(px9Var, mgf.l(1.0f, 0, -2));
        addView(linearLayout, mgf.e(-1, -2, 51));
        px9 px9Var2 = new px9(context, h8cVar);
        this.h = px9Var2;
        px9Var2.setPadding(cn.M(2.0f), cn.M(2.0f), cn.M(2.0f), cn.M(1.0f));
        px9Var2.setAllowNewlines(false);
        px9Var2.setInputType(147457);
        px9Var2.setListener(new s3a(this));
        px9Var2.setDelegate(new r04(this) {
            public final w3a b;

            {
                this.b = this;
            }

            @Override
            public final void u() {
                byte b = r2;
                w3a w3aVar = this.b;
                switch (b) {
                    case 0:
                        if (!w3aVar.W && w3aVar.y != null) {
                            w3aVar.K();
                            w3a.b(w3aVar.y.b, w3aVar.f.getText());
                            t3a t3aVar = w3aVar.H;
                            if (t3aVar != null) {
                                ((lz9) t3aVar).a.e4();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        if (w3aVar.y != null) {
                            w3aVar.v();
                            t3a t3aVar2 = w3aVar.H;
                            if (t3aVar2 != null) {
                                ((lz9) t3aVar2).a.e4();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        px9Var2.setVisibility(8);
        addView(px9Var2, mgf.e(-1, -2, 51));
        I();
    }

    public static String E(String str) {
        if (str != null && !str.isEmpty()) {
            if (str.charAt(0) == '/') {
                for (int i = 0; i < str.length(); i++) {
                    char charAt = str.charAt(i);
                    if (charAt == ' ' || charAt == '\n' || charAt == '\t') {
                        return null;
                    }
                }
                return str;
            }
        }
        return null;
    }

    public static void b(TL_iv.PageBlock pageBlock, CharSequence charSequence) {
        pageBlock.text = y3a.f(charSequence);
    }

    public static void c(TL_iv.PageBlock pageBlock, String str) {
        TL_iv.textPlain textplain = new TL_iv.textPlain();
        textplain.text = str;
        pageBlock.text = textplain;
    }

    private String getHint() {
        int i;
        nn0 nn0Var = this.y;
        if (nn0Var != null) {
            TL_iv.PageBlock pageBlock = nn0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockHeading1) {
                if (nn0Var.p) {
                    i = 2131753967;
                } else {
                    i = 2131753983;
                }
                return xo6.M0(i, null);
            } else if (pageBlock instanceof TL_iv.pageBlockHeading2) {
                return xo6.M0(2131753982, null);
            } else {
                if (pageBlock instanceof TL_iv.pageBlockHeading3) {
                    return xo6.M0(2131753981, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading4) {
                    return xo6.M0(2131753980, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading5) {
                    return xo6.M0(2131753979, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockHeading6) {
                    return xo6.M0(2131753978, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                    return xo6.M0(2131753972, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    return xo6.M0(2131753969, null);
                }
                if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                    return xo6.M0(2131753969, null);
                }
                if (nn0Var.q) {
                    return xo6.M0(2131753968, null);
                }
            }
        }
        return null;
    }

    public static void h(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
            TL_iv.pageBlockBlockquote pageblockblockquote = (TL_iv.pageBlockBlockquote) pageBlock;
            if (pageblockblockquote.caption == null) {
                pageblockblockquote.caption = new TL_iv.textEmpty();
            }
        } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
            TL_iv.pageBlockPullquote pageblockpullquote = (TL_iv.pageBlockPullquote) pageBlock;
            if (pageblockpullquote.caption == null) {
                pageblockpullquote.caption = new TL_iv.textEmpty();
            }
        }
    }

    public static TL_iv.RichText i(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
            return ((TL_iv.pageBlockBlockquote) pageBlock).caption;
        }
        if (pageBlock instanceof TL_iv.pageBlockPullquote) {
            return ((TL_iv.pageBlockPullquote) pageBlock).caption;
        }
        return null;
    }

    public static boolean k(px9 px9Var, int i, int i2, int i3, int i4) {
        if (px9Var.length() != 0 || i3 < i || i3 > px9Var.getWidth() + i || i4 < i2 || i4 > px9Var.getHeight() + i2) {
            return false;
        }
        return true;
    }

    public static boolean n(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockBlockquote) && !(pageBlock instanceof TL_iv.pageBlockPullquote)) {
            return false;
        }
        return true;
    }

    public static int p(String str) {
        if (str == null) {
            return 0;
        }
        String lowerCase = str.trim().toLowerCase();
        if (!lowerCase.equals("/img") && !lowerCase.equals("/pic") && !lowerCase.equals("/image") && !lowerCase.equals("/picture") && !lowerCase.equals("/photo")) {
            if (!lowerCase.equals("/vid") && !lowerCase.equals("/video")) {
                if (!lowerCase.equals("/audio") && !lowerCase.equals("/music")) {
                    if (!lowerCase.equals("/map") && !lowerCase.equals("/location") && !lowerCase.equals("/loc")) {
                        if (!lowerCase.equals("/latex") && !lowerCase.equals("/equation") && !lowerCase.equals("/math")) {
                            if (!lowerCase.equals("/toggle") && !lowerCase.equals("/details")) {
                                if (!lowerCase.equals("/button")) {
                                    return 0;
                                }
                                return 7;
                            }
                            return 6;
                        }
                        return 3;
                    }
                    return 2;
                }
                return 1;
            }
            return 5;
        }
        return 4;
    }

    public static v3a q(nn0 nn0Var, String str) {
        int i;
        int i2;
        char charAt;
        char charAt2;
        if (str != null && nn0Var != null) {
            String trim = str.trim();
            int i3 = 2;
            if (trim.length() == 3 && (((charAt2 = trim.charAt(0)) == '-' || charAt2 == '*' || charAt2 == '_') && trim.charAt(1) == charAt2 && trim.charAt(2) == charAt2)) {
                return new v3a(new TL_iv.pageBlockDivider(), 0, 0);
            }
            String lowerCase = trim.toLowerCase();
            if (lowerCase.length() == 3 && lowerCase.charAt(0) == '/' && lowerCase.charAt(1) == 'h' && (charAt = lowerCase.charAt(2)) >= '1' && charAt <= '6') {
                return new v3a(u(charAt - '0'), nn0Var.c, nn0Var.d);
            }
            if (!lowerCase.equals("/code") && !lowerCase.equals("/pre") && !lowerCase.equals("/preformatted")) {
                if (lowerCase.equals("/footer")) {
                    return new v3a(new TL_iv.pageBlockFooter(), 0, 0);
                }
                if (!lowerCase.equals("/quote") && !lowerCase.equals("/blockquote")) {
                    if (lowerCase.equals("/pullquote")) {
                        TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                        pageblockpullquote.caption = new TL_iv.textEmpty();
                        return new v3a(pageblockpullquote, 0, 0);
                    } else if (lowerCase.equals("/table") || lowerCase.startsWith("/table ")) {
                        if (lowerCase.length() > 7) {
                            String trim2 = lowerCase.substring(7).trim();
                            int indexOf = trim2.indexOf(120);
                            if (indexOf < 0) {
                                indexOf = trim2.indexOf(88);
                            }
                            if (indexOf > 0) {
                                try {
                                    i2 = Math.max(1, Math.min(20, Integer.parseInt(trim2.substring(0, indexOf).trim())));
                                    try {
                                        i3 = Math.max(1, Math.min(20, Integer.parseInt(trim2.substring(indexOf + 1).trim())));
                                    } catch (NumberFormatException unused) {
                                    }
                                } catch (NumberFormatException unused2) {
                                    i2 = 2;
                                }
                                i = i3;
                                i3 = i2;
                                return new v3a(t(i3, i), 0, 0);
                            }
                        }
                        i = 2;
                        return new v3a(t(i3, i), 0, 0);
                    } else {
                        return null;
                    }
                }
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                return new v3a(pageblockblockquote, 0, 0);
            }
            return new v3a(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        return null;
    }

    public static v3a r(nn0 nn0Var, String str) {
        int length;
        boolean z;
        char charAt;
        if (nn0Var != null && str != null && (length = str.length()) >= 2) {
            int i = length - 1;
            if (str.charAt(i) == ' ') {
                TL_iv.PageBlock pageBlock = nn0Var.b;
                boolean z2 = pageBlock instanceof TL_iv.pageBlockParagraph;
                if (!(pageBlock instanceof TL_iv.pageBlockHeading1) && !(pageBlock instanceof TL_iv.pageBlockHeading2) && !(pageBlock instanceof TL_iv.pageBlockHeading3) && !(pageBlock instanceof TL_iv.pageBlockHeading4) && !(pageBlock instanceof TL_iv.pageBlockHeading5) && !(pageBlock instanceof TL_iv.pageBlockHeading6)) {
                    z = false;
                } else {
                    z = true;
                }
                if (str.charAt(0) == '#' && (z2 || z)) {
                    int i2 = 0;
                    for (int i3 = 0; i3 < i; i3++) {
                        if (str.charAt(i3) == '#') {
                            i2++;
                        } else {
                            return null;
                        }
                    }
                    if (i2 >= 1 && i2 <= 6) {
                        return new v3a(u(i2), nn0Var.c, nn0Var.d);
                    }
                    return null;
                } else if (z2) {
                    if (nn0Var.c == 0 && length == 2) {
                        char charAt2 = str.charAt(0);
                        if (charAt2 != '-' && charAt2 != '*' && charAt2 != '+') {
                            if (charAt2 == '|') {
                                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                                pageblockblockquote.caption = new TL_iv.textEmpty();
                                return new v3a(pageblockblockquote, 0, 0);
                            }
                        } else {
                            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                            c(pageblockparagraph, "");
                            return new v3a(pageblockparagraph, 1, 0);
                        }
                    }
                    if (nn0Var.c == 0 && length == 3 && str.charAt(0) == '[' && str.charAt(1) == ']') {
                        return s(false);
                    }
                    if (nn0Var.c == 0 && length == 4 && str.charAt(0) == '[' && str.charAt(2) == ']') {
                        char charAt3 = str.charAt(1);
                        if (charAt3 == ' ') {
                            return s(false);
                        }
                        if (charAt3 == 'x' || charAt3 == 'X') {
                            return s(true);
                        }
                    }
                    if (nn0Var.c == 0 && length == 3 && Character.isDigit(str.charAt(0)) && ((charAt = str.charAt(1)) == '.' || charAt == ')')) {
                        TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                        c(pageblockparagraph2, "");
                        return new v3a(pageblockparagraph2, 1, 1);
                    } else if (nn0Var.c == 0 && length == 4) {
                        char charAt4 = str.charAt(0);
                        if ((charAt4 == '-' || charAt4 == '*' || charAt4 == '_') && str.charAt(1) == charAt4 && str.charAt(2) == charAt4) {
                            return new v3a(new TL_iv.pageBlockDivider(), 0, 0);
                        }
                        if (charAt4 == '`' && str.charAt(1) == '`' && str.charAt(2) == '`') {
                            return new v3a(new TL_iv.pageBlockPreformatted(), 0, 0);
                        }
                        return null;
                    } else {
                        return null;
                    }
                } else {
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public static v3a s(boolean z) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        c(pageblockparagraph, "");
        return new v3a(pageblockparagraph, 1, 0, true, z);
    }

    public static TL_iv.pageBlockTable t(int i, int i2) {
        TL_iv.pageBlockTable pageblocktable = new TL_iv.pageBlockTable();
        pageblocktable.bordered = true;
        pageblocktable.striped = false;
        pageblocktable.title = new TL_iv.textEmpty();
        pageblocktable.rows = new ArrayList<>();
        for (int i3 = 0; i3 < i; i3++) {
            TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
            pagetablerow.cells = new ArrayList<>();
            for (int i4 = 0; i4 < i2; i4++) {
                pagetablerow.cells.add(l3c.f());
            }
            pageblocktable.rows.add(pagetablerow);
        }
        return pageblocktable;
    }

    public static TL_iv.PageBlock u(int i) {
        switch (i) {
            case 1:
                return new TL_iv.pageBlockHeading1();
            case 2:
                return new TL_iv.pageBlockHeading2();
            case 3:
                return new TL_iv.pageBlockHeading3();
            case 4:
                return new TL_iv.pageBlockHeading4();
            case 5:
                return new TL_iv.pageBlockHeading5();
            case 6:
                return new TL_iv.pageBlockHeading6();
            default:
                return null;
        }
    }

    public static boolean x(px9 px9Var, int i, int i2, int i3, int i4) {
        int lineForVertical;
        Layout layout = px9Var.getLayout();
        if (layout != null && px9Var.length() != 0) {
            int paddingLeft = i3 - (px9Var.getPaddingLeft() + i);
            int paddingTop = i4 - (px9Var.getPaddingTop() + i2);
            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
                int M = cn.M(24.0f);
                int max = Math.max(0, (px9Var.getWidth() - px9Var.getPaddingLeft()) - px9Var.getPaddingRight());
                float f = M;
                float max2 = Math.max(0.0f, layout.getLineLeft(lineForVertical) - f);
                float min = Math.min(max, layout.getLineRight(lineForVertical) + f);
                float f2 = paddingLeft;
                if (f2 >= max2 && f2 <= min) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String y(TL_iv.PageBlock pageBlock) {
        if (pageBlock == null) {
            return null;
        }
        return y3a.l(pageBlock.text);
    }

    public static SpannableStringBuilder z(TL_iv.PageBlock pageBlock) {
        if (pageBlock == null) {
            return null;
        }
        return y3a.r(pageBlock.text, pageBlock, true);
    }

    public final void A() {
        this.f.P();
    }

    public final void B() {
        Runnable runnable = this.K;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.K = null;
        }
        nn0 nn0Var = this.y;
        if (nn0Var != null) {
            TL_iv.PageBlock pageBlock = nn0Var.b;
            if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                sy9 sy9Var = new sy9(this, (byte) 1);
                this.K = sy9Var;
                postDelayed(sy9Var, 100L);
                return;
            }
        }
        this.M++;
        Editable text = this.f.getText();
        if (text != null) {
            for (vo2 vo2Var : (vo2[]) text.getSpans(0, text.length(), vo2.class)) {
                text.removeSpan(vo2Var);
            }
        }
        this.L = null;
    }

    public final void C(xw9 xw9Var) {
        if (this.H != null && this.y != null && xw9Var != null) {
            List<String> list = xw9Var.c;
            if (!list.isEmpty()) {
                for (String str : list) {
                    int p = p(str);
                    if (p != 0) {
                        ((lz9) this.H).c(this.y, p);
                        return;
                    }
                    v3a q = q(this.y, str);
                    if (q == null) {
                        q = r(this.y, rl4.q(str, " "));
                        continue;
                    }
                    if (q != null) {
                        ((lz9) this.H).d(this.y, q.a, q.b, q.c, q.d, q.e);
                        return;
                    }
                }
            }
        }
    }

    public final void D(Editable editable) {
        co[] coVarArr;
        nn0 nn0Var = this.y;
        if (nn0Var != null && b0a.G3(nn0Var.b) && j19.B(editable)) {
            px9 px9Var = this.f;
            Paint.FontMetricsInt fontMetricsInt = px9Var.getPaint().getFontMetricsInt();
            int max = Math.max(1, Math.round((px9Var.getTextSize() * 0.85f) / 1.2f));
            for (r24 r24Var : (r24[]) editable.getSpans(0, editable.length(), r24.class)) {
                r24Var.b = 0.85f;
            }
            for (co coVar : (co[]) editable.getSpans(0, editable.length(), co.class)) {
                coVar.replaceFontMetrics(fontMetricsInt);
                coVar.setSize(max);
            }
        }
    }

    public final void F() {
        t3a t3aVar;
        int i;
        int i2;
        nn0 nn0Var = this.y;
        if (nn0Var != null && nn0Var.c > 0 && (t3aVar = this.H) != null) {
            int b = ((lz9) t3aVar).b(nn0Var);
            int a = ((lz9) this.H).a(this.y);
            nn0 nn0Var2 = this.y;
            if (nn0Var2.n) {
                if (nn0Var2.l <= 0) {
                    b = 0;
                } else {
                    b = cn.M(((i2 - 1) << 4) + 10);
                }
            }
            nn0 nn0Var3 = this.y;
            if (nn0Var3.o) {
                if (nn0Var3.m <= 0) {
                    a = 0;
                } else {
                    a = cn.M(((i - 1) << 4) + 10);
                }
            }
            if (b != getPaddingTop() || a != getPaddingBottom()) {
                setPadding(getPaddingLeft(), b, getPaddingRight(), a);
            }
        }
    }

    public final void G() {
        nn0 nn0Var = this.y;
        px9 px9Var = this.f;
        px9 px9Var2 = this.h;
        if (nn0Var != null && n(nn0Var.b) && (px9Var.length() > 0 || px9Var2.length() > 0)) {
            if (px9Var2.getVisibility() != 0) {
                px9Var2.setVisibility(0);
                requestLayout();
            }
        } else if (px9Var2.getVisibility() != 8) {
            if (px9Var2.isFocused()) {
                px9Var.requestFocus();
            }
            px9Var2.setVisibility(8);
            requestLayout();
        }
    }

    public final void H() {
        int i;
        Layout layout;
        int lineStart;
        px9 px9Var = this.f;
        if (px9Var.getText() != null) {
            Editable text = px9Var.getText();
            int i2 = -1;
            if (m() && ((TL_iv.pageBlockBlockquote) this.y.b).collapsed && (layout = px9Var.getLayout()) != null && layout.getLineCount() > 3 && (lineStart = layout.getLineStart(3)) < (i = text.length())) {
                i2 = lineStart;
            } else {
                i = -1;
            }
            if (i2 == this.U && i == this.V) {
                return;
            }
            this.W = true;
            try {
                um umVar = this.T;
                if (umVar != null) {
                    text.removeSpan(umVar);
                }
                if (i2 >= 0) {
                    um umVar2 = this.T;
                    if (umVar2 == null) {
                        umVar2 = new um(this, (byte) 2);
                        this.T = umVar2;
                    }
                    text.setSpan(umVar2, i2, i, 33);
                }
                this.W = false;
                this.U = i2;
                this.V = i;
            } catch (Throwable th) {
                this.W = false;
                throw th;
            }
        }
    }

    public final void I() {
        this.f.updateColors();
        px9 px9Var = this.h;
        if (px9Var != null) {
            px9Var.updateColors();
        }
        int i = l8c.A6;
        h8c h8cVar = this.a;
        this.d.setTextColor(l8c.u0(i, h8cVar));
        if (this.O != null) {
            int u0 = l8c.u0(l8c.xi, h8cVar);
            Drawable drawable = this.O;
            if (drawable != this.a0 || u0 != this.b0) {
                this.a0 = drawable;
                this.b0 = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
        }
        ss9 ss9Var = this.N;
        if (ss9Var != null) {
            kmf.a(ss9Var, h8cVar);
        }
    }

    public final void J(TL_iv.PageBlock pageBlock, boolean z) {
        float f;
        boolean z2 = pageBlock instanceof TL_iv.pageBlockPreformatted;
        LinearLayout linearLayout = this.s;
        if (!z2) {
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
                return;
            }
            return;
        }
        if (linearLayout != null && z) {
            cn.F2(linearLayout);
            this.s = null;
        }
        if (this.s == null) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            this.s = linearLayout2;
            linearLayout2.setOrientation(0);
            LinearLayout linearLayout3 = this.s;
            int i = l8c.c6;
            n9c.R(linearLayout3, l8c.W(l8c.u0(i, this.a), cn.M(3.0f), cn.M(3.0f)), null, n9c.M(i), this.a);
            this.s.setPadding(cn.M(6.0f), cn.M(2.0f), cn.M(2.0f), cn.M(2.0f));
            addView(this.s, mgf.d(-2, -2.0f, 53, 0.0f, -15.0f, -5.0f, 0.0f));
            TextView textView = new TextView(getContext());
            this.w = textView;
            textView.setTextSize(1, 12.0f);
            this.w.setGravity(17);
            this.s.addView(this.w, mgf.t(-2, -2, 16, 0, 0, 0, 0));
            ImageView imageView = new ImageView(getContext());
            this.x = imageView;
            imageView.setImageResource(2131230877);
            this.s.addView(this.x, mgf.s(16, 16, 16, 0.0f, 0.66f, 0.0f, 0.0f));
            c49 c49Var = cp2.a;
            synchronized (c49Var.a) {
                if (!c49Var.f) {
                    c49Var.b.execute(new x39(c49Var, (byte) 1));
                }
            }
            this.s.setOnClickListener(new o3a(this, (byte) 1));
            this.s.setOnLongClickListener(new Object());
        }
        String str = ((TL_iv.pageBlockPreformatted) pageBlock).language;
        int i2 = l8c.A6;
        int u0 = l8c.u0(i2, this.a);
        float f2 = 0.75f;
        if (TextUtils.isEmpty(str)) {
            f = 0.5f;
        } else {
            f = 0.75f;
        }
        l8c.q1(f, u0);
        if (TextUtils.isEmpty(str)) {
            f2 = 0.5f;
        }
        j9c K = n9c.K(f2, i2);
        ImageView imageView2 = this.x;
        h8c h8cVar = this.a;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i3 = K.a;
        float f3 = K.d;
        int P = n9c.P(i3, -1, 2, f3, h8cVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView2.setColorFilter(porterDuffColorFilter);
        n9c.N(imageView2, 5, i3, -1, 2, f3, h8cVar, P, porterDuffColorFilter).h = mode;
        n9c.Y(this.w, K, this.a);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView textView2 = this.w;
        if (isEmpty) {
            textView2.setText(xo6.M0(2131753970, null));
        } else {
            textView2.setText(ci7.b(str));
        }
        this.s.setVisibility(0);
    }

    public final void K() {
        Typeface typeface;
        nn0 nn0Var = this.y;
        boolean z = false;
        if (nn0Var != null && nn0Var.d > 0) {
            px9 px9Var = this.f;
            if (px9Var.length() > 0 && (px9Var.c(0, 1) & 1) != 0) {
                z = true;
            }
        }
        if (z) {
            typeface = cn.o();
        } else {
            typeface = null;
        }
        this.d.setTypeface(typeface);
        nn0 nn0Var2 = this.y;
        if (nn0Var2 != null && nn0Var2.d > 0) {
            a(nn0Var2);
        }
    }

    public final void a(nn0 nn0Var) {
        int i;
        int c;
        int i2;
        nn0 nn0Var2;
        int i3;
        String i4;
        int i5 = nn0Var.c;
        x79 x79Var = this.e;
        w8 w8Var = this.d;
        View view = this.c;
        if (i5 <= 0) {
            view.setVisibility(8);
            w8Var.setVisibility(8);
            x79Var.setVisibility(8);
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = cn.M(24.0f) * (i5 - 1);
        view.setLayoutParams(layoutParams);
        if (i5 > 1) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        if (nn0Var.e) {
            w8Var.setVisibility(8);
            x79Var.setVisibility(0);
            ((CheckBoxBase) x79Var.b).f(-1, nn0Var.f, false);
            return;
        }
        x79Var.setVisibility(8);
        w8Var.setVisibility(0);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) w8Var.getLayoutParams();
        if (nn0Var.d == 0) {
            c = cn.M(18.0f);
        } else {
            t3a t3aVar = this.H;
            if (t3aVar != null) {
                TextPaint paint = w8Var.getPaint();
                ArrayList arrayList = ((lz9) t3aVar).a.w3;
                int indexOf = arrayList.indexOf(nn0Var);
                if (indexOf >= 0 && (i2 = nn0Var.c) > 0 && nn0Var.d > 0) {
                    int i6 = indexOf;
                    while (i6 > 0) {
                        nn0 nn0Var3 = (nn0) arrayList.get(i6 - 1);
                        int i7 = nn0Var3.c;
                        if (i7 < i2 || (i7 == i2 && nn0Var3.d <= 0)) {
                            break;
                        }
                        i6--;
                    }
                    int i8 = indexOf + 1;
                    while (i8 < arrayList.size() && (i3 = (nn0Var2 = (nn0) arrayList.get(i8)).c) >= i2 && (i3 != i2 || nn0Var2.d > 0)) {
                        i8++;
                    }
                    Paint paint2 = new Paint(paint);
                    paint2.setTypeface(cn.o());
                    float f = 0.0f;
                    while (i6 < i8) {
                        nn0 nn0Var4 = (nn0) arrayList.get(i6);
                        if (nn0Var4.c == i2 && nn0Var4.d > 0) {
                            f = Math.max(f, paint2.measureText(nn0Var4.d + "."));
                        }
                        i6++;
                    }
                    c = yz6.c(10.0f, (int) Math.ceil(f), cn.M(28.0f));
                } else {
                    c = yz6.c(10.0f, (int) Math.ceil(paint.measureText(xyb.i(new StringBuilder(), nn0Var.d, "."))), cn.M(28.0f));
                }
            } else {
                int M = cn.M(28.0f);
                TextPaint paint3 = w8Var.getPaint();
                c = yz6.c(10.0f, (int) Math.ceil(paint3.measureText(nn0Var.d + ".")), M);
            }
        }
        if (layoutParams2.width != c) {
            layoutParams2.width = c;
            w8Var.setLayoutParams(layoutParams2);
        }
        if (nn0Var.d == 0) {
            i4 = "";
        } else {
            i4 = xyb.i(new StringBuilder(), nn0Var.d, ".");
        }
        w8Var.setText(i4);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.xi));
    }

    public final void d(defpackage.nn0 r27, defpackage.t3a r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w3a.d(nn0, t3a, boolean):void");
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w3a.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (j() && this.P != null) {
            boolean contains = this.Q.contains(motionEvent.getX(), motionEvent.getY());
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked == 3 && this.R) {
                            this.R = false;
                            this.P.d(false);
                            return true;
                        }
                    } else if (this.R) {
                        this.P.d(contains);
                        return true;
                    }
                } else if (this.R) {
                    this.R = false;
                    this.P.d(false);
                    if (contains && m()) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = (TL_iv.pageBlockBlockquote) this.y.b;
                        pageblockblockquote.collapsed = !pageblockblockquote.collapsed;
                        H();
                        invalidate();
                        t3a t3aVar = this.H;
                        if (t3aVar != null) {
                            b0a b0aVar = ((lz9) t3aVar).a;
                            py9 py9Var = b0aVar.U3;
                            if (py9Var != null) {
                                py9Var.g();
                            }
                            b0aVar.s3.onContentChanged();
                        }
                    }
                    return true;
                }
            } else if (contains) {
                this.R = true;
                this.P.d(true);
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final int e(int i, int i2) {
        Layout layout;
        qk4 qk4Var;
        int M;
        boolean z;
        if (j()) {
            px9 px9Var = this.h;
            if (px9Var.getVisibility() == 0 && (layout = px9Var.getLayout()) != null && layout.getLineCount() > 0) {
                if (this.P == null) {
                    this.P = new qk4(this);
                }
                boolean z2 = true;
                int lineCount = layout.getLineCount() - 1;
                int measuredHeight = this.b.getMeasuredHeight() + getPaddingTop();
                float lineRight = layout.getLineRight(lineCount) + px9Var.getPaddingLeft() + getPaddingLeft();
                float lineTop = layout.getLineTop(lineCount) + px9Var.getPaddingTop() + measuredHeight;
                float lineBottom = layout.getLineBottom(lineCount) + px9Var.getPaddingTop() + measuredHeight;
                int M2 = cn.M(3.333f);
                this.P.getClass();
                float y = yz6.y(16.0f, i, M2) - ((cn.M(23.66f) + qk4Var.a) + (cn.M(3.333f) << 1));
                this.P.getClass();
                int i3 = i2 - M2;
                float M3 = i3 - cn.M(17.66f);
                float f = i3;
                if (lineRight > y) {
                    z = true;
                } else {
                    z = false;
                }
                if (lineBottom <= M3 || lineTop >= f) {
                    z2 = false;
                }
                if (z && z2) {
                    return (int) Math.ceil(Math.max(0.0f, (((lineBottom + cn.M(4.0f)) + M) + M2) - i2));
                }
            }
        }
        return 0;
    }

    public final void f() {
        nn0 nn0Var = this.y;
        if (nn0Var != null) {
            h(nn0Var.b);
        }
        px9 px9Var = this.h;
        if (px9Var.getVisibility() != 0) {
            px9Var.setVisibility(0);
            requestLayout();
        }
        px9Var.P();
        px9Var.setSelection(px9Var.length());
    }

    @Override
    public final void g(ArrayList arrayList) {
        Layout layout;
        px9 px9Var = this.f;
        Layout layout2 = px9Var.getLayout();
        if (layout2 != null) {
            LinearLayout linearLayout = this.b;
            arrayList.add(new y2a(layout2, px9Var.getPaddingLeft() + px9Var.getLeft() + linearLayout.getLeft(), px9Var.getPaddingTop() + px9Var.getTop() + linearLayout.getTop(), (byte) 1));
        }
        px9 px9Var2 = this.h;
        if (px9Var2.getVisibility() == 0 && (layout = px9Var2.getLayout()) != null) {
            arrayList.add(new y2a(layout, px9Var2.getPaddingLeft() + px9Var2.getLeft(), px9Var2.getPaddingTop() + px9Var2.getTop(), (byte) 2));
        }
    }

    public px9 getAuthorEditText() {
        return this.h;
    }

    public px9 getEditText() {
        return this.f;
    }

    public nn0 getRow() {
        return this.y;
    }

    public gv4 getStyleDelegate() {
        return this.f;
    }

    public final boolean j() {
        Layout layout;
        if (!m() || (layout = this.f.getLayout()) == null || layout.getLineCount() <= 3) {
            return false;
        }
        return true;
    }

    public final boolean l() {
        if (this.h.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final boolean m() {
        nn0 nn0Var = this.y;
        if (nn0Var != null && (nn0Var.b instanceof TL_iv.pageBlockBlockquote)) {
            return true;
        }
        return false;
    }

    public final void o(boolean z) {
        t3a t3aVar;
        this.f.setHint(getHint());
        if (!z && (t3aVar = this.H) != null) {
            ((lz9) t3aVar).a.s3.i(this, null);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        H();
        px9 px9Var = this.h;
        if (px9Var.getVisibility() == 8) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        LinearLayout linearLayout = this.b;
        linearLayout.layout(paddingLeft, paddingTop, linearLayout.getMeasuredWidth() + paddingLeft, linearLayout.getMeasuredHeight() + paddingTop);
        int measuredHeight = linearLayout.getMeasuredHeight() + paddingTop;
        px9Var.layout(paddingLeft, measuredHeight, px9Var.getMeasuredWidth() + paddingLeft, px9Var.getMeasuredHeight() + measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        F();
        int size = View.MeasureSpec.getSize(i);
        px9 px9Var = this.h;
        if (px9Var.getVisibility() == 8) {
            this.S = 0;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), i2);
            return;
        }
        int max = Math.max(0, (size - getPaddingLeft()) - getPaddingRight());
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        LinearLayout linearLayout = this.b;
        linearLayout.measure(makeMeasureSpec, 0);
        px9Var.measure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), 0);
        int measuredHeight = linearLayout.getMeasuredHeight() + getPaddingTop();
        int paddingBottom = getPaddingBottom() + px9Var.getMeasuredHeight() + measuredHeight;
        int e = e(size, paddingBottom);
        this.S = e;
        setMeasuredDimension(size, paddingBottom + e);
    }

    public void setLocked(boolean z) {
        this.f.setLocked(z);
        this.h.setLocked(z);
    }

    public void setShowCommandBackground(boolean z) {
        if (this.c0 == z) {
            return;
        }
        this.c0 = z;
        invalidate();
    }

    @Override
    public final void updateColors() {
        try {
            I();
            if (getBackground() instanceof iy9) {
                ((iy9) getBackground()).a(l8c.u0(l8c.X5, this.a));
                invalidate();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void v() {
        nn0 nn0Var = this.y;
        if (nn0Var != null && n(nn0Var.b)) {
            TL_iv.PageBlock pageBlock = this.y.b;
            TL_iv.RichText f = y3a.f(this.h.getText());
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                ((TL_iv.pageBlockBlockquote) pageBlock).caption = f;
            } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                ((TL_iv.pageBlockPullquote) pageBlock).caption = f;
            }
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable)) {
            qk4 qk4Var = this.P;
            if (qk4Var != null) {
                if (drawable != ((jp) qk4Var.e) && drawable != ((ij9) qk4Var.f)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void w() {
        nn0 nn0Var = this.y;
        if (nn0Var != null) {
            b(nn0Var.b, this.f.getText());
        }
    }
}

package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
public final class z0 extends FrameLayout implements ptb {
    public final int a;
    public final stb b;
    public int c;
    public boolean d;
    public TL_aicompose.AiComposeTone e;
    public boolean f;
    public final af0 h;
    public final TextView n;
    public float r;

    public z0(int i, stb stbVar, Context context) {
        super(context);
        this.d = true;
        this.a = i;
        this.b = stbVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        addView(linearLayout, tye.d(-2, -2.0f, 17, 0.0f, 2.0f, 0.0f, 2.0f));
        af0 af0Var = new af0(context);
        this.h = af0Var;
        es7.i(af0Var);
        linearLayout.addView(af0Var, tye.t(24, 24, 49, 0, 4, 0, 0));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setTypeface(ol.o());
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        textView.setSingleLine();
        linearLayout.addView(textView, tye.t(-2, -2, 49, 0, 2, 0, 0));
        e5f.b(this, 0.05f, 1.5f);
        b(true, 0.0f);
    }

    public final void a(String str, CharSequence charSequence, Long l) {
        int i;
        this.f = true;
        af0 af0Var = this.h;
        af0Var.setColorFilter(null);
        af0Var.setImageDrawable(sx3.g(str));
        this.n.setText(charSequence);
        int i2 = this.a;
        if (ConnectionsManager.getInstance(i2).isTestBackend()) {
            i = 0;
            while (i < 4) {
                if (ygc.h(i).o() && !ConnectionsManager.getInstance(i).isTestBackend()) {
                    break;
                }
                i++;
            }
        }
        i = i2;
        if (l != null) {
            af0Var.setAnimatedEmojiDrawable(new dm(9, i2, l.longValue()));
        } else if (!TextUtils.isEmpty(str)) {
            TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
            tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
            hw6.d0(i).m0(tL_inputStickerSetShortName, null, false, false, new y0(this, str, (byte) 0));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.Fi));
        hashSet.add(Integer.valueOf(xtb.i6));
    }

    public final void b(boolean z, float f) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (!z && Math.abs(f - this.r) < 0.01f) {
            return;
        }
        this.r = f;
        int i = xtb.G6;
        stb stbVar = this.b;
        int v0 = xtb.v0(i, stbVar);
        int i2 = xtb.Fi;
        int f2 = lo2.f(f, v0, xtb.v0(i2, stbVar));
        int f3 = lo2.f(f, xtb.v0(i, stbVar), xtb.v0(i2, stbVar));
        if (!this.f) {
            porterDuffColorFilter = new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN);
        } else {
            porterDuffColorFilter = null;
        }
        af0 af0Var = this.h;
        af0Var.setColorFilter(porterDuffColorFilter);
        af0Var.setEmojiColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        af0Var.invalidate();
        this.n.setTextColor(f3);
    }

    @Override
    public final void updateColors() {
        int v0;
        b(true, this.r);
        boolean z = this.d;
        stb stbVar = this.b;
        if (z) {
            v0 = xtb.p1(0.1f, xtb.v0(xtb.Fi, stbVar));
        } else {
            v0 = xtb.v0(xtb.i6, stbVar);
        }
        int i = this.c;
        setBackground(xtb.Y(v0, i, i));
    }
}

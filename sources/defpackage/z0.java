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
public final class z0 extends FrameLayout implements hqb {
    public final int a;
    public final kqb b;
    public int c;
    public boolean d;
    public TL_aicompose.AiComposeTone e;
    public boolean f;
    public final de0 h;
    public final TextView n;
    public float r;

    public z0(int i, kqb kqbVar, Context context) {
        super(context);
        this.d = true;
        this.a = i;
        this.b = kqbVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        addView(linearLayout, que.d(-2, -2.0f, 17, 0.0f, 2.0f, 0.0f, 2.0f));
        de0 de0Var = new de0(context);
        this.h = de0Var;
        ep7.i(de0Var);
        linearLayout.addView(de0Var, que.t(24, 24, 49, 0, 4, 0, 0));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        textView.setSingleLine();
        linearLayout.addView(textView, que.t(-2, -2, 49, 0, 2, 0, 0));
        g1f.b(this, 0.05f, 1.5f);
        b(true, 0.0f);
    }

    public final void a(String str, CharSequence charSequence, Long l) {
        int i;
        this.f = true;
        de0 de0Var = this.h;
        de0Var.setColorFilter(null);
        de0Var.setImageDrawable(yv3.g(str));
        this.n.setText(charSequence);
        int i2 = this.a;
        if (ConnectionsManager.getInstance(i2).isTestBackend()) {
            i = 0;
            while (i < 4) {
                if (pdc.h(i).o() && !ConnectionsManager.getInstance(i).isTestBackend()) {
                    break;
                }
                i++;
            }
        }
        i = i2;
        if (l != null) {
            de0Var.setAnimatedEmojiDrawable(new vl(9, i2, l.longValue()));
        } else if (!TextUtils.isEmpty(str)) {
            TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
            tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
            ot6.d0(i).m0(tL_inputStickerSetShortName, null, false, false, new y0(this, str, (byte) 0));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.Fi));
        hashSet.add(Integer.valueOf(pqb.i6));
    }

    public final void b(boolean z, float f) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (!z && Math.abs(f - this.r) < 0.01f) {
            return;
        }
        this.r = f;
        int i = pqb.G6;
        kqb kqbVar = this.b;
        int v0 = pqb.v0(i, kqbVar);
        int i2 = pqb.Fi;
        int f2 = en2.f(f, v0, pqb.v0(i2, kqbVar));
        int f3 = en2.f(f, pqb.v0(i, kqbVar), pqb.v0(i2, kqbVar));
        if (!this.f) {
            porterDuffColorFilter = new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN);
        } else {
            porterDuffColorFilter = null;
        }
        de0 de0Var = this.h;
        de0Var.setColorFilter(porterDuffColorFilter);
        de0Var.setEmojiColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        de0Var.invalidate();
        this.n.setTextColor(f3);
    }

    @Override
    public final void updateColors() {
        int v0;
        b(true, this.r);
        boolean z = this.d;
        kqb kqbVar = this.b;
        if (z) {
            v0 = pqb.p1(0.1f, pqb.v0(pqb.Fi, kqbVar));
        } else {
            v0 = pqb.v0(pqb.i6, kqbVar);
        }
        int i = this.c;
        setBackground(pqb.Y(v0, i, i));
    }
}

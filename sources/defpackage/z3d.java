package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class z3d extends dic implements zu7 {
    @Override
    public final void Z(ArrayList arrayList, bic bicVar) {
        ma5 ma5Var = c.D(this.currentAccount).g;
        if (!ma5Var.d.isEmpty()) {
            arrayList.add(sgc.v(kh6.M0(2131742790, null)));
        }
        ArrayList arrayList2 = ma5Var.d;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            int i2 = x3d.b;
            sgc L = sgc.L(x3d.class);
            L.H = (TL_wallet.tonConnectSession) obj;
            arrayList.add(L);
        }
        arrayList.add(sgc.D(kh6.M0(2131742739, null)));
    }

    @Override
    public final CharSequence a0() {
        return kh6.M0(2131742740, null);
    }

    @Override
    public final void b0(sgc sgcVar, View view) {
        String M0;
        String str;
        TLRPC.WebDocument webDocument;
        Object obj = sgcVar.H;
        if (obj instanceof TL_wallet.tonConnectSession) {
            TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj;
            Activity parentActivity = getParentActivity();
            iwb resourceProvider = getResourceProvider();
            jp9 jp9Var = new jp9(this, tonconnectsession, (byte) 26);
            LinearLayout l = lu2.l(parentActivity, 1);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            ImageView imageView = new ImageView(parentActivity);
            imageView.setImageResource(2131231247);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i = nwb.i6;
            pg0 f0 = nwb.f0(nwb.w0(i, resourceProvider), 1, -1);
            hxb M = lxb.M(i);
            imageView.setBackground(f0);
            lxb.j(imageView, f0, null, M, resourceProvider);
            int i2 = nwb.G6;
            lxb.s(imageView, i2, resourceProvider, PorterDuff.Mode.SRC_IN);
            w7f.a(imageView);
            frameLayout.addView(imageView, k1f.d(48, 48.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f));
            lf0 lf0Var = new lf0(parentActivity);
            lf0Var.setRoundRadius(bm.M(38.0f));
            TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
            if (tonconnectmanifest != null && (webDocument = tonconnectmanifest.icon) != null) {
                lf0Var.q(ws5.p(q6d.c(webDocument)), "76_76", null, tonconnectsession.manifest);
            }
            frameLayout.addView(lf0Var, k1f.d(76, 76.0f, 49, 0.0f, 32.0f, 0.0f, 0.0f));
            l.addView(frameLayout, k1f.o(-1, -2));
            TextView textView = new TextView(parentActivity);
            textView.setTypeface(bm.o());
            textView.setTextSize(1, 20.0f);
            textView.setGravity(17);
            TL_wallet.tonConnectManifest tonconnectmanifest2 = tonconnectsession.manifest;
            if (tonconnectmanifest2 != null) {
                M0 = tonconnectmanifest2.name;
            } else {
                M0 = kh6.M0(2131742742, null);
            }
            textView.setText(M0);
            lxb.X(textView, i2, resourceProvider);
            l.addView(textView, k1f.t(-2, -2, 49, 36, 16, 36, 0));
            TL_wallet.tonConnectManifest tonconnectmanifest3 = tonconnectsession.manifest;
            if (tonconnectmanifest3 != null) {
                str = tonconnectmanifest3.url;
            } else {
                str = null;
            }
            String K0 = bm.K0(str, false);
            if (!TextUtils.isEmpty(K0)) {
                TextView textView2 = new TextView(parentActivity);
                js8.v(textView2, 1, 14.0f);
                lxb.X(textView2, nwb.Di, resourceProvider);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) K0);
                textView2.setText(spannableStringBuilder);
                l.addView(textView2, k1f.t(-2, -2, 49, 36, 6, 36, 0));
            }
            TextView textView3 = new TextView(parentActivity);
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(17);
            textView3.setText(kh6.M0(2131742741, null));
            lxb.X(textView3, i2, resourceProvider);
            l.addView(textView3, k1f.t(-2, -2, 49, 36, 16, 36, 28));
            l61 l61Var = new l61(resourceProvider, parentActivity, true);
            l61Var.setRoundRadius(24);
            l61Var.setText(kh6.M0(2131742714, null));
            int i3 = nwb.q7;
            l61Var.setColor(nwb.w0(i3, resourceProvider));
            if (l61Var.getBackground() != null) {
                Drawable background = l61Var.getBackground();
                hxb M2 = lxb.M(i3);
                l61Var.setBackground(background);
                lxb.j(l61Var, background, M2, null, resourceProvider);
            }
            l.addView(l61Var, k1f.t(-1, 44, 1, 16, 0, 16, 16));
            lr7 lr7Var = new lr7(parentActivity, l, resourceProvider);
            lr7Var.show();
            imageView.setOnClickListener(new q95(lr7Var, (byte) 1));
            l61Var.setOnClickListener(new wg(l61Var, jp9Var, lr7Var, resourceProvider, (byte) 22));
        }
    }

    @Override
    public final boolean c0(sgc sgcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.y1();
        this.a.setClipToPadding(false);
        return this.fragmentView;
    }

    public final void d0(TL_wallet.tonConnectSession tonconnectsession, glc glcVar) {
        ma5 ma5Var = c.D(this.currentAccount).g;
        ma5Var.getClass();
        bm.f3(new ii4(ma5Var, tonconnectsession, glcVar, (byte) 13));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        if (i == dv7.e4 && (zaVar = this.a) != null) {
            zaVar.h3.O(true);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, dv7.e4);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, dv7.e4);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.a.setPadding(0, 0, 0, i4);
        this.a.setClipToPadding(false);
    }
}

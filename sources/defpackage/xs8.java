package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.media.projection.MediaProjectionManager;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
public final class xs8 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public xs8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        vmc vmcVar;
        ubf ubfVar;
        nm0 nm0Var;
        us9 us9Var;
        byte b = this.a;
        nlg nlgVar = null;
        nlgVar = null;
        nlgVar = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                us8 us8Var = (us8) ((ys8) obj);
                at8 at8Var = us8Var.e.s;
                zs8 zs8Var = (zs8) us8Var.getTag(2131296587);
                if (zs8Var.b.size() > 15) {
                    boolean z = zs8Var.e;
                    zs8Var.e = !z;
                    if (!z) {
                        zs8Var.f = 10;
                    }
                    at8Var.z0(us8Var);
                    at8Var.l1.X(true);
                    return;
                }
                return;
            case 1:
                PremiumPreviewFragment.C0();
                PremiumPreviewFragment.w0(((pv8) obj).n2, null, "profile", null);
                return;
            case 2:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                aw8 aw8Var = (aw8) premiumPreviewFragment.d.get(premiumPreviewFragment.e);
                aw8 aw8Var2 = premiumPreviewFragment.f;
                if (aw8Var2 != null && (vmcVar = aw8Var2.a) != null && vmcVar.transaction != null) {
                    String str = ck0.h().f;
                    if (!TextUtils.isEmpty(str)) {
                        ?? obj2 = new Object();
                        obj2.b = str;
                        obj2.a = (byte) 5;
                        nlgVar = obj2;
                    } else {
                        ej6.j("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                        return;
                    }
                }
                PremiumPreviewFragment.w0(premiumPreviewFragment, aw8Var, "settings", nlgVar);
                return;
            case 3:
                final dw8 dw8Var = (dw8) obj;
                n8 n8Var = dw8Var.K2;
                if (!n8Var.a.U) {
                    n8Var.b(true);
                    String str2 = dw8Var.L2;
                    ubf ubfVar2 = new ubf() {
                        @Override
                        public final void a(Object obj3) {
                            byte b2 = r2;
                            dw8 dw8Var2 = dw8Var;
                            switch (b2) {
                                case 0:
                                    Void r5 = (Void) obj3;
                                    dw8Var2.K2.b(false);
                                    dw8Var2.dismiss();
                                    nm.i3(new bw8(dw8Var2, (byte) 1), 200L);
                                    return;
                                default:
                                    dw8Var2.K2.b(false);
                                    xo0.c((TLRPC.TL_error) obj3, (FrameLayout) dw8Var2.b, dw8Var2.K0, new bw8(dw8Var2, (byte) 0));
                                    return;
                            }
                        }
                    };
                    ubf ubfVar3 = new ubf() {
                        @Override
                        public final void a(Object obj3) {
                            byte b2 = r2;
                            dw8 dw8Var2 = dw8Var;
                            switch (b2) {
                                case 0:
                                    Void r5 = (Void) obj3;
                                    dw8Var2.K2.b(false);
                                    dw8Var2.dismiss();
                                    nm.i3(new bw8(dw8Var2, (byte) 1), 200L);
                                    return;
                                default:
                                    dw8Var2.K2.b(false);
                                    xo0.c((TLRPC.TL_error) obj3, (FrameLayout) dw8Var2.b, dw8Var2.K0, new bw8(dw8Var2, (byte) 0));
                                    return;
                            }
                        }
                    };
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(t9f.w0);
                    ?? tLMethod = new TLMethod();
                    tLMethod.slug = str2;
                    connectionsManager.sendRequest(tLMethod, new ep0(ubfVar3, ubfVar2, (byte) 0), 2);
                    return;
                }
                return;
            case 4:
                ((fw8) obj).dismiss();
                return;
            case 5:
                pw8 pw8Var = ((ow8) obj).y;
                if (pw8Var.r && (ubfVar = pw8Var.f) != null) {
                    ubfVar.a(5);
                    return;
                }
                return;
            case 6:
                PrivacyControlActivity privacyControlActivity = ((sx8) obj).d;
                privacyControlActivity.showDialog(new dv8((e) privacyControlActivity, 27, false));
                return;
            case 7:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                privacySettingsActivity.getClass();
                oi2 oi2Var = (oi2) view;
                int intValue = ((Integer) oi2Var.getTag()).intValue();
                boolean[] zArr = privacySettingsActivity.d0;
                boolean z2 = !zArr[intValue];
                zArr[intValue] = z2;
                oi2Var.c(z2, true);
                return;
            case 8:
                cy8 cy8Var = (cy8) obj;
                if (!cy8Var.a) {
                    if (cy8Var.y == 0 && cy8Var.H) {
                        ((Activity) cy8Var.getContext()).startActivityForResult(((MediaProjectionManager) cy8Var.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        cy8Var.a(false, true);
                        return;
                    }
                }
                return;
            case 9:
                flf flfVar = (flf) obj;
                if (!flfVar.a) {
                    if (flfVar.x == 0) {
                        ((Activity) flfVar.getContext()).startActivityForResult(((MediaProjectionManager) flfVar.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        flfVar.a(false, true);
                        return;
                    }
                }
                return;
            case 10:
                ((b69) obj).dismiss();
                return;
            case 11:
                p79 p79Var = (p79) obj;
                ProxyListActivity proxyListActivity = p79Var.s;
                zoa zoaVar = p79Var.d;
                ?? eVar = new e(null);
                eVar.e = new tma[3];
                eVar.f = new fje[2];
                eVar.s = new pc9[3];
                eVar.H = 1.0f;
                eVar.I = new float[2];
                eVar.J = true;
                eVar.P = new s79(eVar, (byte) 0);
                eVar.N = zoaVar;
                proxyListActivity.presentFragment((e) eVar);
                return;
            case 12:
                ((i99) obj).c.b.a.presentFragment(new PremiumPreviewFragment(0, "qr_emoji"));
                return;
            case 13:
                ll9 ll9Var = (ll9) obj;
                w61 w61Var = ll9Var.s;
                if (w61Var.h0 && !w61Var.U) {
                    w61Var.setLoading(true);
                    ml9 ml9Var = ll9Var.w;
                    CharSequence text = ((TextView) ll9Var.h.b).getText();
                    byte[] bArr = ll9Var.d.option;
                    String charSequence = ll9Var.n.getText().toString();
                    int i = ml9.u1;
                    ml9Var.G0(text, bArr, charSequence);
                    return;
                }
                return;
            case 14:
                kl9 kl9Var = (kl9) ((fq0) obj).e;
                if (kl9Var != null) {
                    kl9Var.run();
                    return;
                }
                return;
            case 15:
                kp9 kp9Var = (kp9) obj;
                or9 or9Var = kp9Var.h;
                if (or9Var != null && (nm0Var = kp9Var.f) != null) {
                    fs9 fs9Var = or9Var.a;
                    if (fs9.C3(nm0Var)) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) nm0Var.b;
                        uq9 uq9Var = fs9Var.U3;
                        if (uq9Var != null) {
                            uq9Var.d();
                        }
                        pageblockdetails.open = !pageblockdetails.open;
                        fs9Var.j3.O(true);
                        uq9 uq9Var2 = fs9Var.U3;
                        if (uq9Var2 != null) {
                            uq9Var2.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 16:
                ws9 ws9Var = (ws9) obj;
                nm0 nm0Var2 = ws9Var.a;
                if (nm0Var2 != null && (us9Var = ws9Var.K) != null) {
                    ((bs9) us9Var).a.s3.P(nm0Var2);
                    return;
                }
                return;
            case 17:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                if (saveToGallerySettingsActivity.d) {
                    LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                    f3a f3aVar = saveToGallerySettingsActivity.c;
                    l.put(f3aVar.d, f3aVar);
                    saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                }
                saveToGallerySettingsActivity.finishFragment();
                return;
            case 18:
                ((l4a) obj).onBackPressed();
                return;
            case 19:
                ((e44) obj).f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            case 20:
                ((nk5) obj).dismiss();
                return;
            case 21:
                z5a z5aVar = (z5a) ((vc) obj).d;
                Activity activity = z5aVar.J;
                e eVar2 = z5aVar.K;
                int i2 = j81.l1;
                if (eVar2 != null && activity != null) {
                    final j81 j81Var = new j81((byte) 1, activity, false);
                    j81Var.x0 = false;
                    j81Var.w0 = false;
                    int i3 = yle.X5;
                    j81Var.F(i3);
                    LinearLayout linearLayout = new LinearLayout(activity);
                    linearLayout.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(activity);
                    frameLayout.addView(linearLayout);
                    ImageView imageView = new ImageView(activity);
                    imageView.setBackground(yle.d0(yle.u0(yle.c6, j81Var.K0), 1, -1));
                    ane.s(imageView, yle.sj, j81Var.K0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setImageResource(2131231318);
                    imageView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r2;
                            j81 j81Var2 = j81Var;
                            switch (b2) {
                                case 0:
                                    j81Var2.dismiss();
                                    return;
                                default:
                                    j81Var2.dismiss();
                                    bu3 q = bu3.q(j81Var2.a);
                                    q.L.clear();
                                    q.getNotificationCenter().k(314, new Object[0]);
                                    q.getMessagesStorage().a.b(new xt3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    int M = nm.M(8.0f);
                    imageView.setPadding(M, M, M, M);
                    frameLayout.addView(imageView, euh.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                    tcb tcbVar = new tcb(activity, j81Var.a);
                    tcbVar.setStickerNum(9);
                    tcbVar.getImageReceiver().L(1);
                    linearLayout.addView(tcbVar, euh.t(110, 110, 1, 0, 26, 0, 0));
                    TextView textView = new TextView(activity);
                    textView.setGravity(1);
                    int i4 = yle.d5;
                    ane.X(textView, i4, null);
                    eu2.q(20.0f, 1, 2131751269, textView, null);
                    linearLayout.addView(textView, euh.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
                    TextView textView2 = new TextView(activity);
                    textView2.setGravity(1);
                    textView2.setTextSize(1, 14.0f);
                    ane.X(textView2, i4, null);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    textView2.setText(fj6.a0("DownloadedFilesMessage", null, 2131751268, new Object[0]));
                    linearLayout.addView(textView2, euh.d(-1, -2.0f, 0, 28.0f, 7.0f, 28.0f, 0.0f));
                    TextView textView3 = new TextView(activity);
                    textView3.setGravity(17);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView3.setEllipsize(truncateAt);
                    textView3.setSingleLine(true);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTypeface(nm.o());
                    textView3.setText(fj6.M0(2131748303, null));
                    ane.X(textView3, yle.Bi, null);
                    int M2 = nm.M(8.0f);
                    int i5 = yle.xi;
                    int v0 = yle.v0(null, i5, false);
                    int p = so2.p(yle.v0(null, i3, false), 120);
                    qw9 h0 = yle.h0(M2, M2, M2, M2, v0, p, p);
                    wme M3 = ane.M(i5);
                    wme g = ane.g(i3, 120);
                    textView3.setBackground(h0);
                    ane.j(textView3, h0, M3, g, null);
                    linearLayout.addView(textView3, euh.d(-1, 48.0f, 0, 14.0f, 28.0f, 14.0f, 6.0f));
                    TextView textView4 = new TextView(activity);
                    textView4.setGravity(17);
                    textView4.setEllipsize(truncateAt);
                    textView4.setSingleLine(true);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTypeface(nm.o());
                    textView4.setText(fj6.M0(2131752016, null));
                    ane.X(textView4, i5, null);
                    int M4 = nm.M(8.0f);
                    int p2 = so2.p(yle.v0(null, i5, false), 120);
                    qw9 h02 = yle.h0(M4, M4, M4, M4, 0, p2, p2);
                    wme g2 = ane.g(i5, 120);
                    textView4.setBackground(h02);
                    ane.j(textView4, h02, null, g2, null);
                    textView4.setLetterSpacing(0.025f);
                    linearLayout.addView(textView4, euh.d(-1, 48.0f, 0, 14.0f, 0.0f, 14.0f, 6.0f));
                    NestedScrollView nestedScrollView = new NestedScrollView(activity);
                    nestedScrollView.addView(frameLayout);
                    j81Var.Q = nestedScrollView;
                    textView3.setOnClickListener(new vh3(j81Var, eVar2, (byte) 8));
                    textView4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r2;
                            j81 j81Var2 = j81Var;
                            switch (b2) {
                                case 0:
                                    j81Var2.dismiss();
                                    return;
                                default:
                                    j81Var2.dismiss();
                                    bu3 q = bu3.q(j81Var2.a);
                                    q.L.clear();
                                    q.getNotificationCenter().k(314, new Object[0]);
                                    q.getMessagesStorage().a.b(new xt3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    j81Var.show();
                    return;
                }
                return;
            case 22:
                wc wcVar = ((b6a) obj).d;
                wcVar.setText("");
                nm.J3(wcVar);
                return;
            case 23:
                new dv8(((m6a) obj).b, 24, true).show();
                return;
            case 24:
                ((l7a) obj).R(false);
                return;
            case 25:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                dc7 dc7Var = secretMediaViewer.j0;
                if (dc7Var != null) {
                    TLRPC.Message message = dc7Var.k;
                    if (message.destroyTime != 0 || message.ttl == Integer.MAX_VALUE) {
                        an5 an5Var = secretMediaViewer.r;
                        if (an5Var.c0) {
                            an5Var.f(true);
                            return;
                        } else {
                            secretMediaViewer.m();
                            return;
                        }
                    }
                    return;
                }
                return;
            case 26:
                ((hw0) obj).finishFragment();
                return;
            case 27:
                yba ybaVar = (yba) obj;
                if (ybaVar.U1 instanceof k2d) {
                    w61 w61Var2 = ybaVar.b2;
                    if (!w61Var2.U) {
                        w61Var2.setLoading(true);
                        ybaVar.U0((k2d) ybaVar.U1, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                Runnable runnable = ((tca) obj).e;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            default:
                eea eeaVar = (eea) obj;
                vk vkVar = eeaVar.x1.a;
                vk vkVar2 = vk.b;
                if (vkVar == vkVar2) {
                    vkVar2 = vk.a;
                }
                eeaVar.A0(uk.j(0L, vkVar2), true, false, true);
                eeaVar.l1.setText("");
                return;
        }
    }
}

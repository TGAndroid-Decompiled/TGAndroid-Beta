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
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;
public final class zt8 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public zt8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        glc glcVar;
        vl0 vl0Var;
        yq9 yq9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((cu8) obj).dismiss();
                return;
            case 1:
                lu8 lu8Var = ((ku8) obj).y;
                if (lu8Var.r && (glcVar = lu8Var.f) != null) {
                    glcVar.a(5);
                    return;
                }
                return;
            case 2:
                PrivacyControlActivity privacyControlActivity = ((pv8) obj).d;
                privacyControlActivity.showDialog(new ys8((e) privacyControlActivity, 27, false));
                return;
            case 3:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                privacySettingsActivity.getClass();
                ri2 ri2Var = (ri2) view;
                int intValue = ((Integer) ri2Var.getTag()).intValue();
                boolean[] zArr = privacySettingsActivity.a0;
                boolean z = !zArr[intValue];
                zArr[intValue] = z;
                ri2Var.c(z, true);
                return;
            case 4:
                bw8 bw8Var = (bw8) obj;
                if (!bw8Var.a) {
                    if (bw8Var.y == 0 && bw8Var.E) {
                        ((Activity) bw8Var.getContext()).startActivityForResult(((MediaProjectionManager) bw8Var.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        bw8Var.a(false, true);
                        return;
                    }
                }
                return;
            case 5:
                ysc yscVar = (ysc) obj;
                if (!yscVar.a) {
                    if (yscVar.x == 0) {
                        ((Activity) yscVar.getContext()).startActivityForResult(((MediaProjectionManager) yscVar.getContext().getSystemService("media_projection")).createScreenCaptureIntent(), 520);
                        return;
                    } else {
                        yscVar.a(false, true);
                        return;
                    }
                }
                return;
            case 6:
                ((d49) obj).dismiss();
                return;
            case 7:
                s59 s59Var = (s59) obj;
                ProxyListActivity proxyListActivity = s59Var.s;
                ana anaVar = s59Var.d;
                ?? eVar = new e(null);
                eVar.e = new ska[3];
                eVar.f = new wtb[2];
                eVar.s = new pa9[3];
                eVar.E = 1.0f;
                eVar.F = new float[2];
                eVar.G = true;
                eVar.M = new v59(eVar, (byte) 0);
                eVar.K = anaVar;
                proxyListActivity.presentFragment((e) eVar);
                return;
            case 8:
                ((i79) obj).c.b.a.presentFragment(new PremiumPreviewFragment(0, "qr_emoji"));
                return;
            case 9:
                sj9 sj9Var = (sj9) obj;
                l61 l61Var = sj9Var.s;
                if (l61Var.e0 && !l61Var.R) {
                    l61Var.setLoading(true);
                    tj9 tj9Var = sj9Var.w;
                    CharSequence text = ((TextView) sj9Var.h.b).getText();
                    byte[] bArr = sj9Var.d.option;
                    String charSequence = sj9Var.n.getText().toString();
                    int i = tj9.r1;
                    tj9Var.F0(text, bArr, charSequence);
                    return;
                }
                return;
            case 10:
                pj9 pj9Var = (pj9) ((rp0) obj).e;
                if (pj9Var != null) {
                    pj9Var.run();
                    return;
                }
                return;
            case 11:
                jl9 jl9Var = (jl9) obj;
                al9 al9Var = jl9Var.d;
                if (!jl9Var.f0() && TextUtils.isEmpty(al9Var.c)) {
                    al9Var.s = al9Var.g();
                    al9Var.t = al9Var.h();
                    al9Var.u = al9Var.f();
                } else {
                    al9Var.j();
                }
                mi2 mi2Var = jl9Var.L;
                if (mi2Var != null) {
                    mi2Var.a(al9Var.p(), true);
                }
                jl9Var.a0();
                return;
            case 12:
                mn9 mn9Var = (mn9) obj;
                sp9 sp9Var = mn9Var.h;
                if (sp9Var != null && (vl0Var = mn9Var.f) != null) {
                    jq9 jq9Var = sp9Var.a;
                    if (jq9.A3(vl0Var)) {
                        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) vl0Var.b;
                        wo9 wo9Var = jq9Var.S3;
                        if (wo9Var != null) {
                            wo9Var.d();
                        }
                        pageblockdetails.open = !pageblockdetails.open;
                        jq9Var.h3.O(true);
                        wo9 wo9Var2 = jq9Var.S3;
                        if (wo9Var2 != null) {
                            wo9Var2.h();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ar9 ar9Var = (ar9) obj;
                vl0 vl0Var2 = ar9Var.a;
                if (vl0Var2 != null && (yq9Var = ar9Var.H) != null) {
                    ((fq9) yq9Var).a.q3.s(vl0Var2);
                    return;
                }
                return;
            case 14:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                if (saveToGallerySettingsActivity.d) {
                    LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                    f1a f1aVar = saveToGallerySettingsActivity.c;
                    l.put(f1aVar.d, f1aVar);
                    saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                }
                saveToGallerySettingsActivity.finishFragment();
                return;
            case 15:
                ((j2a) obj).onBackPressed();
                return;
            case 16:
                ((i34) obj).f.a(((Integer) view.getTag(2131296463)).intValue());
                return;
            case 17:
                ((kj5) obj).dismiss();
                return;
            case 18:
                y3a y3aVar = (y3a) ((wy0) obj).d;
                Activity activity = y3aVar.G;
                e eVar2 = y3aVar.H;
                int i2 = z71.i1;
                if (eVar2 != null && activity != null) {
                    final z71 z71Var = new z71((byte) 1, activity, false);
                    z71Var.u0 = false;
                    z71Var.t0 = false;
                    int i3 = nwb.d6;
                    z71Var.I(i3);
                    LinearLayout linearLayout = new LinearLayout(activity);
                    linearLayout.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(activity);
                    frameLayout.addView(linearLayout);
                    ImageView imageView = new ImageView(activity);
                    imageView.setBackground(nwb.f0(nwb.w0(nwb.i6, z71Var.H0), 1, -1));
                    lxb.s(imageView, nwb.yj, z71Var.H0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setImageResource(2131231315);
                    imageView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r2;
                            z71 z71Var2 = z71Var;
                            switch (b2) {
                                case 0:
                                    z71Var2.dismiss();
                                    return;
                                default:
                                    z71Var2.dismiss();
                                    ws3 q = ws3.q(z71Var2.a);
                                    q.I.clear();
                                    q.getNotificationCenter().k(310, new Object[0]);
                                    q.getMessagesStorage().a.b(new ss3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    int M = bm.M(8.0f);
                    imageView.setPadding(M, M, M, M);
                    frameLayout.addView(imageView, k1f.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                    lbb lbbVar = new lbb(activity, z71Var.a);
                    lbbVar.setStickerNum(9);
                    lbbVar.getImageReceiver().M(1);
                    linearLayout.addView(lbbVar, k1f.t(110, 110, 1, 0, 26, 0, 0));
                    TextView textView = new TextView(activity);
                    textView.setGravity(1);
                    int i4 = nwb.j5;
                    lxb.X(textView, i4, null);
                    lu2.q(20.0f, 1, 2131751304, textView, null);
                    linearLayout.addView(textView, k1f.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
                    TextView textView2 = new TextView(activity);
                    textView2.setGravity(1);
                    textView2.setTextSize(1, 14.0f);
                    lxb.X(textView2, i4, null);
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    textView2.setText(kh6.a0("DownloadedFilesMessage", null, 2131751303, new Object[0]));
                    linearLayout.addView(textView2, k1f.d(-1, -2.0f, 0, 28.0f, 7.0f, 28.0f, 0.0f));
                    TextView textView3 = new TextView(activity);
                    textView3.setGravity(17);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView3.setEllipsize(truncateAt);
                    textView3.setSingleLine(true);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTypeface(bm.o());
                    textView3.setText(kh6.M0(2131748432, null));
                    lxb.X(textView3, nwb.Hi, null);
                    int M2 = bm.M(8.0f);
                    int i5 = nwb.Di;
                    int x0 = nwb.x0(null, i5, false);
                    int o = vo2.o(nwb.x0(null, i3, false), 120);
                    pg0 i0 = nwb.i0(M2, M2, M2, M2, x0, o, o);
                    hxb M3 = lxb.M(i5);
                    hxb g = lxb.g(i3, 120);
                    textView3.setBackground(i0);
                    lxb.j(textView3, i0, M3, g, null);
                    linearLayout.addView(textView3, k1f.d(-1, 48.0f, 0, 14.0f, 28.0f, 14.0f, 6.0f));
                    TextView textView4 = new TextView(activity);
                    textView4.setGravity(17);
                    textView4.setEllipsize(truncateAt);
                    textView4.setSingleLine(true);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTypeface(bm.o());
                    textView4.setText(kh6.M0(2131752051, null));
                    lxb.X(textView4, i5, null);
                    int M4 = bm.M(8.0f);
                    int o2 = vo2.o(nwb.x0(null, i5, false), 120);
                    pg0 i02 = nwb.i0(M4, M4, M4, M4, 0, o2, o2);
                    hxb g2 = lxb.g(i5, 120);
                    textView4.setBackground(i02);
                    lxb.j(textView4, i02, null, g2, null);
                    textView4.setLetterSpacing(0.025f);
                    linearLayout.addView(textView4, k1f.d(-1, 48.0f, 0, 14.0f, 0.0f, 14.0f, 6.0f));
                    NestedScrollView nestedScrollView = new NestedScrollView(activity);
                    nestedScrollView.addView(frameLayout);
                    z71Var.N = nestedScrollView;
                    textView3.setOnClickListener(new tg3(z71Var, eVar2, (byte) 8));
                    textView4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r2;
                            z71 z71Var2 = z71Var;
                            switch (b2) {
                                case 0:
                                    z71Var2.dismiss();
                                    return;
                                default:
                                    z71Var2.dismiss();
                                    ws3 q = ws3.q(z71Var2.a);
                                    q.I.clear();
                                    q.getNotificationCenter().k(310, new Object[0]);
                                    q.getMessagesStorage().a.b(new ss3(q, (byte) 2));
                                    return;
                            }
                        }
                    });
                    z71Var.show();
                    return;
                }
                return;
            case 19:
                gu0 gu0Var = ((a4a) obj).d;
                gu0Var.setText("");
                bm.H3(gu0Var);
                return;
            case 20:
                new ys8(((m4a) obj).b, 24, true).show();
                return;
            case 21:
                ((k5a) obj).R(false);
                return;
            case 22:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) obj;
                pa7 pa7Var = secretMediaViewer.g0;
                if (pa7Var != null) {
                    TLRPC.Message message = pa7Var.k;
                    if (message.destroyTime != 0 || message.ttl == Integer.MAX_VALUE) {
                        yl5 yl5Var = secretMediaViewer.r;
                        if (yl5Var.W) {
                            yl5Var.f(true);
                            return;
                        } else {
                            secretMediaViewer.m();
                            return;
                        }
                    }
                    return;
                }
                return;
            case 23:
                aaa aaaVar = (aaa) obj;
                if (aaaVar.R1 instanceof TLRPC.User) {
                    l61 l61Var2 = aaaVar.Y1;
                    if (!l61Var2.R) {
                        l61Var2.setLoading(true);
                        aaaVar.T0((TLRPC.User) aaaVar.R1, null, null);
                        return;
                    }
                    return;
                }
                return;
            case 24:
                Runnable runnable = ((uaa) obj).e;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 25:
                fca fcaVar = (fca) obj;
                jk jkVar = fcaVar.u1.a;
                jk jkVar2 = jk.b;
                if (jkVar == jkVar2) {
                    jkVar2 = jk.a;
                }
                fcaVar.z0(ik.j(0L, jkVar2), true, false, true);
                fcaVar.i1.setText("");
                return;
            case 26:
                SessionsActivity sessionsActivity = ((yia) obj).f;
                if (sessionsActivity.getParentActivity() != null) {
                    if (sessionsActivity.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                        sessionsActivity.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                        return;
                    } else {
                        wb1.j0(sessionsActivity.getParentActivity(), 2, new wia(sessionsActivity));
                        return;
                    }
                }
                return;
            case 27:
                vma vmaVar = (vma) ((my3) obj).w;
                ArrayList arrayList = vmaVar.s;
                if (!arrayList.isEmpty()) {
                    vmaVar.r = TextUtils.join(" ", arrayList).toString();
                    vmaVar.n = false;
                    vmaVar.d();
                    vmaVar.x = null;
                    if (vmaVar.b != 0) {
                        vmaVar.b = (byte) 0;
                        uma umaVar = vmaVar.I;
                        if (umaVar != null) {
                            ((hj3) umaVar).h(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 28:
                e eVar3 = ((vpa) obj).f.y1;
                if (eVar3 != null && eVar3.getParentLayout() != null) {
                    ((ActionBarLayout) eVar3.getParentLayout()).p();
                    return;
                }
                return;
            default:
                ((jea) obj).run();
                return;
        }
    }
}

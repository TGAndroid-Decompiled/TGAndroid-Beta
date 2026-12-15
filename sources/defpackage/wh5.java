package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Collection;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class wh5 {
    public static void a(de deVar, u11 u11Var, TLObject tLObject, final int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        ConferenceCall conferenceCall;
        TLRPC.GroupCall groupCall;
        LaunchActivity launchActivity;
        if (deVar != null) {
            deVar.dismiss();
        }
        if (u11Var != null) {
            u11Var.b();
        }
        if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            ij7.s1(i).k4(groupcall.users, false);
            ij7.s1(i).d4(groupcall.chats, false);
            if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null && (groupCall = conferenceCall.groupCall) != null && groupcall.call.id == groupCall.id && (launchActivity = LaunchActivity.I1) != null) {
                sf5.N0(launchActivity, k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                return;
            }
            ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
            s83 s83Var = new s83();
            vy0 vy0Var = new vy0(1, (rxb) s83Var, (Context) activity, false);
            vy0Var.G();
            LinearLayout k = zu2.k(activity, 1);
            k.setPadding(bm.M(14.0f), 0, bm.M(14.0f), bm.M(8.0f));
            FrameLayout frameLayout = new FrameLayout(activity);
            int M = bm.M(80.0f);
            int i2 = vxb.xi;
            ShapeDrawable H = vxb.H(M, vxb.u0(i2, s83Var));
            tyb M2 = xyb.M(i2);
            frameLayout.setBackground(H);
            xyb.j(frameLayout, H, M2, null, s83Var);
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(2131231096);
            frameLayout.addView(imageView, x2f.e(56, 56, 17));
            k.addView(frameLayout, x2f.t(80, 80, 1, 2, 21, 2, 13));
            int i3 = vxb.A6;
            dd6 a = abf.a(activity, 20.0f, i3, true, s83Var);
            a.setText(fi6.M0(2131749183, null));
            a.setGravity(17);
            k.addView(a, x2f.t(-1, -2, 1, 2, 0, 2, 4));
            List list = (List) Collection.EL.stream(arrayList).map(new h10((byte) 9)).filter(new Predicate() {
                public final Predicate and(Predicate predicate) {
                    return Predicate$CC.$default$and(this, predicate);
                }

                public final Predicate negate() {
                    return Predicate$CC.$default$negate(this);
                }

                public final Predicate or(Predicate predicate) {
                    return Predicate$CC.$default$or(this, predicate);
                }

                @Override
                public final boolean test(Object obj) {
                    Long l = (Long) obj;
                    if (l.longValue() != wkc.h(i).e() && l.longValue() != 0) {
                        return true;
                    }
                    return false;
                }
            }).collect(Collectors.toList());
            boolean isEmpty = list.isEmpty();
            dd6 a2 = abf.a(activity, 14.0f, i3, false, s83Var);
            a2.setText(bm.V2(fi6.M0(2131749189, null)));
            a2.setGravity(17);
            a2.setMaxWidth(sm5.a(a2.getText(), a2.getPaint()));
            k.addView(a2, x2f.t(-1, -2, 1, 2, 0, 2, 23));
            if (!isEmpty) {
                View view = new View(activity);
                view.setBackgroundColor(-14012362);
                k.addView(view, x2f.n(0.66f, -1, 7, 0, 0, 0, 0));
                sd0 sd0Var = new sd0(activity, false);
                sd0Var.setCentered(true);
                sd0Var.setSize(bm.M(38.0f));
                int min = Math.min(3, list.size());
                sd0Var.setCount(min);
                for (int i4 = 0; i4 < min; i4++) {
                    sd0Var.b(i4, i, ij7.s1(i).X1((Long) list.get(i4)));
                }
                sd0Var.a(false);
                k.addView(sd0Var, x2f.k(2.0f, 11.0f, 5.0f, 0.0f, -1, 58));
                dd6 a3 = abf.a(activity, 14.0f, vxb.A6, false, s83Var);
                a3.setGravity(17);
                if (list.size() == 1) {
                    a3.setText(bm.V2(fi6.a0(null, null, 2131749185, ri3.r(i, ((Long) list.get(0)).longValue()))));
                } else if (list.size() == 2) {
                    a3.setText(bm.V2(fi6.a0(null, null, 2131749184, ri3.r(i, ((Long) list.get(0)).longValue()), ri3.r(i, ((Long) list.get(1)).longValue()))));
                } else {
                    a3.setText(bm.V2(fi6.K("GroupCallLinkText2Many", arrayList.size() - 2, ',', ri3.r(i, ((Long) list.get(0)).longValue()), ri3.r(i, ((Long) list.get(1)).longValue()))));
                }
                a3.setMaxWidth(sm5.a(a3.getText(), a3.getPaint()));
                k.addView(a3, x2f.t(-1, -2, 1, 2, 0, 2, 25));
            }
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
            linearLayout.setClipToPadding(false);
            linearLayout.setOrientation(0);
            int i5 = vxb.c6;
            tv9 V = vxb.V(vxb.u0(i5, s83Var), 20, 20);
            tyb M3 = xyb.M(i5);
            linearLayout.setBackground(V);
            xyb.j(linearLayout, V, null, M3, s83Var);
            yi2 yi2Var = new yi2(24, s83Var, activity);
            yi2Var.b(vxb.b7, vxb.d7, vxb.e7);
            yi2Var.setDrawUnchecked(true);
            yi2Var.a(ij7.e1().getBoolean("callmiconstart", true), false);
            yi2Var.setDrawBackgroundAsArc(10);
            linearLayout.addView(yi2Var, x2f.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView = new TextView(activity);
            xyb.X(textView, vxb.d5, s83Var);
            zu2.p(14.0f, 1, 2131749190, textView, null);
            linearLayout.addView(textView, x2f.t(-2, -2, 16, 9, 0, 0, 0));
            k.addView(linearLayout, x2f.t(-2, 38, 1, 0, 4, 0, 12));
            h9f.b(linearLayout, 0.025f, 1.5f);
            linearLayout.setOnClickListener(new og5(yi2Var, (byte) 4));
            o61 o61Var = new o61(s83Var, activity, true);
            o61Var.setRoundRadius(24);
            o61Var.i(fi6.M0(2131749191, null), false, true);
            k.addView(o61Var, x2f.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 48));
            vy0Var.N = k;
            o61Var.setOnClickListener(new oe2(vy0Var, activity, yi2Var, i, tL_inputGroupCallSlug, (byte) 2));
            vy0Var.G();
            vy0Var.show();
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                e S = LaunchActivity.S();
                if (S != null) {
                    zu2.u(null, 2131748619, m41.b0(S), 2131624012, 36);
                    return;
                }
                return;
            }
            e S2 = LaunchActivity.S();
            if (S2 != null) {
                m41.b0(S2).g0(tL_error, false);
            }
        }
    }

    public static void b(Activity activity, int i, String str, u11 u11Var) {
        de deVar;
        ConferenceCall conferenceCall;
        LaunchActivity launchActivity;
        TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
        tL_inputGroupCallSlug.slug = str;
        if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null) {
            TLRPC.InputGroupCall inputGroupCall = conferenceCall.inputGroupCall;
            if ((inputGroupCall instanceof TLRPC.TL_inputGroupCallSlug) && TextUtils.equals(inputGroupCall.slug, tL_inputGroupCallSlug.slug) && (launchActivity = LaunchActivity.I1) != null) {
                sf5.N0(launchActivity, k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                return;
            }
        }
        if (u11Var == null) {
            de deVar2 = new de(3, null, activity);
            deVar2.r(300L);
            deVar = deVar2;
        } else {
            deVar = null;
        }
        TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
        getgroupcall.call = tL_inputGroupCallSlug;
        getgroupcall.limit = 10;
        int sendRequest = ConnectionsManager.getInstance(i).sendRequest(getgroupcall, new nv0(deVar, u11Var, i, activity, tL_inputGroupCallSlug, (byte) 4));
        if (u11Var != null) {
            u11Var.b = new qv2(i, sendRequest, (byte) 4);
            u11Var.d();
        }
    }
}

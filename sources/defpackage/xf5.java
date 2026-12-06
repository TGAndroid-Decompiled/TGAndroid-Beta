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
public abstract class xf5 {
    public static void a(wd wdVar, p11 p11Var, TLObject tLObject, final int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        ConferenceCall conferenceCall;
        TLRPC.GroupCall groupCall;
        LaunchActivity launchActivity;
        if (wdVar != null) {
            wdVar.dismiss();
        }
        if (p11Var != null) {
            p11Var.b();
        }
        if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            qh7.s1(i).k4(groupcall.users, false);
            qh7.s1(i).d4(groupcall.chats, false);
            if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null && (groupCall = conferenceCall.groupCall) != null && groupcall.call.id == groupCall.id && (launchActivity = LaunchActivity.H1) != null) {
                td5.N0(launchActivity, k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                return;
            }
            ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
            b83 b83Var = new b83();
            qy0 qy0Var = new qy0(1, (nvb) b83Var, (Context) activity, false);
            qy0Var.F();
            LinearLayout l = gu2.l(activity, 1);
            l.setPadding(ul.M(14.0f), 0, ul.M(14.0f), ul.M(8.0f));
            FrameLayout frameLayout = new FrameLayout(activity);
            int M = ul.M(80.0f);
            int i2 = svb.Di;
            ShapeDrawable K = svb.K(M, svb.w0(i2, b83Var));
            mwb M2 = qwb.M(i2);
            frameLayout.setBackground(K);
            qwb.j(frameLayout, K, M2, null, b83Var);
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(2131231096);
            frameLayout.addView(imageView, n0f.e(56, 56, 17));
            l.addView(frameLayout, n0f.t(80, 80, 1, 2, 21, 2, 13));
            int i3 = svb.G6;
            db6 a = s8f.a(activity, 20.0f, i3, true, b83Var);
            a.setText(fg6.M0(2131749209, null));
            a.setGravity(17);
            l.addView(a, n0f.t(-1, -2, 1, 2, 0, 2, 4));
            List list = (List) Collection.EL.stream(arrayList).map(new c10((byte) 9)).filter(new Predicate() {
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
                    Long l2 = (Long) obj;
                    if (l2.longValue() != uic.h(i).e() && l2.longValue() != 0) {
                        return true;
                    }
                    return false;
                }
            }).collect(Collectors.toList());
            boolean isEmpty = list.isEmpty();
            db6 a2 = s8f.a(activity, 14.0f, i3, false, b83Var);
            a2.setText(ul.U2(fg6.M0(2131749215, null)));
            a2.setGravity(17);
            a2.setMaxWidth(uk5.a(a2.getText(), a2.getPaint()));
            l.addView(a2, n0f.t(-1, -2, 1, 2, 0, 2, 23));
            if (!isEmpty) {
                View view = new View(activity);
                view.setBackgroundColor(-14012362);
                l.addView(view, n0f.n(0.66f, -1, 7, 0, 0, 0, 0));
                md0 md0Var = new md0(activity, false);
                md0Var.setCentered(true);
                md0Var.setSize(ul.M(38.0f));
                int min = Math.min(3, list.size());
                md0Var.setCount(min);
                for (int i4 = 0; i4 < min; i4++) {
                    md0Var.b(i4, i, qh7.s1(i).X1((Long) list.get(i4)));
                }
                md0Var.a(false);
                l.addView(md0Var, n0f.k(2.0f, 11.0f, 5.0f, 0.0f, -1, 58));
                db6 a3 = s8f.a(activity, 14.0f, svb.G6, false, b83Var);
                a3.setGravity(17);
                if (list.size() == 1) {
                    a3.setText(ul.U2(fg6.a0(null, null, 2131749211, ai3.r(i, ((Long) list.get(0)).longValue()))));
                } else if (list.size() == 2) {
                    a3.setText(ul.U2(fg6.a0(null, null, 2131749210, ai3.r(i, ((Long) list.get(0)).longValue()), ai3.r(i, ((Long) list.get(1)).longValue()))));
                } else {
                    a3.setText(ul.U2(fg6.K("GroupCallLinkText2Many", arrayList.size() - 2, ',', ai3.r(i, ((Long) list.get(0)).longValue()), ai3.r(i, ((Long) list.get(1)).longValue()))));
                }
                a3.setMaxWidth(uk5.a(a3.getText(), a3.getPaint()));
                l.addView(a3, n0f.t(-1, -2, 1, 2, 0, 2, 25));
            }
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setPadding(ul.M(12.0f), ul.M(8.0f), ul.M(12.0f), ul.M(8.0f));
            linearLayout.setClipToPadding(false);
            linearLayout.setOrientation(0);
            int i5 = svb.i6;
            kg0 Y = svb.Y(svb.w0(i5, b83Var), 20, 20);
            mwb M3 = qwb.M(i5);
            linearLayout.setBackground(Y);
            qwb.j(linearLayout, Y, null, M3, b83Var);
            ii2 ii2Var = new ii2(24, b83Var, activity);
            ii2Var.b(svb.h7, svb.j7, svb.k7);
            ii2Var.setDrawUnchecked(true);
            ii2Var.a(qh7.e1().getBoolean("callmiconstart", true), false);
            ii2Var.setDrawBackgroundAsArc(10);
            linearLayout.addView(ii2Var, n0f.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView = new TextView(activity);
            qwb.X(textView, svb.j5, b83Var);
            gu2.q(14.0f, 1, 2131749216, textView, null);
            linearLayout.addView(textView, n0f.t(-2, -2, 16, 9, 0, 0, 0));
            l.addView(linearLayout, n0f.t(-2, 38, 1, 0, 4, 0, 12));
            b7f.b(linearLayout, 0.025f, 1.5f);
            linearLayout.setOnClickListener(new bf5(ii2Var, (byte) 2));
            g61 g61Var = new g61(b83Var, activity, true);
            g61Var.setRoundRadius(24);
            g61Var.i(fg6.M0(2131749217, null), false, true);
            l.addView(g61Var, n0f.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 48));
            qy0Var.N = l;
            g61Var.setOnClickListener(new fe2(qy0Var, activity, ii2Var, i, tL_inputGroupCallSlug, (byte) 2));
            qy0Var.F();
            qy0Var.show();
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                e S = LaunchActivity.S();
                if (S != null) {
                    gu2.u(null, 2131748645, h41.b0(S), 2131624012, 36);
                    return;
                }
                return;
            }
            e S2 = LaunchActivity.S();
            if (S2 != null) {
                h41.b0(S2).g0(tL_error, false);
            }
        }
    }

    public static void b(Activity activity, int i, String str, p11 p11Var) {
        wd wdVar;
        ConferenceCall conferenceCall;
        LaunchActivity launchActivity;
        TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
        tL_inputGroupCallSlug.slug = str;
        if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null) {
            TLRPC.InputGroupCall inputGroupCall = conferenceCall.inputGroupCall;
            if ((inputGroupCall instanceof TLRPC.TL_inputGroupCallSlug) && TextUtils.equals(inputGroupCall.slug, tL_inputGroupCallSlug.slug) && (launchActivity = LaunchActivity.H1) != null) {
                td5.N0(launchActivity, k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                return;
            }
        }
        if (p11Var == null) {
            wd wdVar2 = new wd(3, null, activity);
            wdVar2.t(300L);
            wdVar = wdVar2;
        } else {
            wdVar = null;
        }
        TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
        getgroupcall.call = tL_inputGroupCallSlug;
        getgroupcall.limit = 10;
        int sendRequest = ConnectionsManager.getInstance(i).sendRequest(getgroupcall, new iv0(wdVar, p11Var, i, activity, tL_inputGroupCallSlug, (byte) 4));
        if (p11Var != null) {
            p11Var.b = new av2(i, sendRequest, (byte) 4);
            p11Var.d();
        }
    }
}

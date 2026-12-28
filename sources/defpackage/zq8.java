package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class zq8 {
    public static int a(xa7 xa7Var) {
        TLRPC.MessageMedia messageMedia;
        long E0;
        int i;
        int i2 = 0;
        if (xa7Var.D == 17) {
            TLRPC.Message message = xa7Var.k;
            int i3 = xa7Var.K1;
            TLRPC.MessageMedia s1 = xa7.s1(message);
            if (TLRPC.TL_messageMediaPoll.class.isInstance(s1)) {
                messageMedia = (TLRPC.MessageMedia) TLRPC.TL_messageMediaPoll.class.cast(s1);
            } else {
                messageMedia = null;
            }
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
            if (tL_messageMediaPoll != null) {
                ojc ojcVar = tL_messageMediaPoll.poll;
                if (ojcVar.closed) {
                    i2 = 8;
                }
                if (ojcVar.subscribers_only) {
                    hfc hfcVar = message.fwd_from;
                    if (hfcVar != null) {
                        E0 = fj3.n(hfcVar.from_id);
                    } else {
                        E0 = xa7.E0(xa7Var.k);
                    }
                    tub O0 = gj7.w1(i3).O0(Long.valueOf(-E0));
                    if (O0 != null) {
                        if (O0.left || O0.kicked) {
                            i2 |= 1;
                        }
                        hfc hfcVar2 = message.fwd_from;
                        if (hfcVar2 != null) {
                            i = hfcVar2.date;
                        } else {
                            i = message.date;
                        }
                        if (i - O0.date < 86400) {
                            i2 |= 2;
                        }
                    }
                }
                ArrayList<String> arrayList = tL_messageMediaPoll.poll.countries_iso2;
                if (arrayList != null && !arrayList.isEmpty()) {
                    if (!tL_messageMediaPoll.poll.countries_iso2.contains((String) gj7.w1(i3).r4.f0.g)) {
                        return i2 | 4;
                    }
                    return i2;
                }
                return i2;
            }
        }
        return 0;
    }

    public static SpannableStringBuilder b(int i, xa7 xa7Var) {
        TLRPC.MessageMedia messageMedia;
        long E0;
        int i2;
        int i3;
        if (xa7Var.D == 17) {
            TLRPC.Message message = xa7Var.k;
            int i4 = xa7Var.K1;
            TLRPC.MessageMedia s1 = xa7.s1(message);
            if (TLRPC.TL_messageMediaPoll.class.isInstance(s1)) {
                messageMedia = (TLRPC.MessageMedia) TLRPC.TL_messageMediaPoll.class.cast(s1);
            } else {
                messageMedia = null;
            }
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
            if (tL_messageMediaPoll != null) {
                if (esg.a(i, 4)) {
                    ArrayList arrayList = new ArrayList(tL_messageMediaPoll.poll.countries_iso2.size());
                    ArrayList<String> arrayList2 = tL_messageMediaPoll.poll.countries_iso2;
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size) {
                        String str = arrayList2.get(i5);
                        i5++;
                        String str2 = str;
                        String i0 = ki6.i0(2131750439, str2);
                        if (!TextUtils.isEmpty(i0)) {
                            str2 = i0;
                        }
                        arrayList.add(str2);
                    }
                    boolean z = tL_messageMediaPoll.poll.subscribers_only;
                    if (arrayList.size() == 1) {
                        if (z) {
                            i3 = 2131746681;
                        } else {
                            i3 = 2131746678;
                        }
                        return nm.X2(ki6.a0(null, null, i3, arrayList.get(0)));
                    }
                    StringBuffer stringBuffer = new StringBuffer();
                    for (int i6 = 0; i6 < arrayList.size() - 1; i6++) {
                        if (stringBuffer.length() > 0) {
                            stringBuffer.append(", ");
                        }
                        stringBuffer.append((String) arrayList.get(i6));
                    }
                    if (z) {
                        i2 = 2131746680;
                    } else {
                        i2 = 2131746677;
                    }
                    return nm.X2(ki6.a0(null, null, i2, stringBuffer, h50.g(1, arrayList)));
                } else if (esg.a(i, 1)) {
                    hfc hfcVar = message.fwd_from;
                    if (hfcVar != null) {
                        E0 = fj3.n(hfcVar.from_id);
                    } else {
                        E0 = xa7.E0(xa7Var.k);
                    }
                    return nm.X2(ki6.a0(null, null, 2131746682, fj3.t(gj7.w1(i4).O0(Long.valueOf(-E0)))));
                } else if (esg.a(i, 2)) {
                    return nm.X2(ki6.M0(2131746679, null));
                }
            }
        }
        return null;
    }
}

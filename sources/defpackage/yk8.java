package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class yk8 {
    public static int a(s67 s67Var) {
        TLRPC.MessageMedia messageMedia;
        long B0;
        int i;
        int i2 = 0;
        if (s67Var.D == 17) {
            TLRPC.Message message = s67Var.k;
            int i3 = s67Var.K1;
            TLRPC.MessageMedia n1 = s67.n1(message);
            if (TLRPC.TL_messageMediaPoll.class.isInstance(n1)) {
                messageMedia = (TLRPC.MessageMedia) TLRPC.TL_messageMediaPoll.class.cast(n1);
            } else {
                messageMedia = null;
            }
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
            if (tL_messageMediaPoll != null) {
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                if (poll.closed) {
                    i2 = 8;
                }
                if (poll.subscribers_only) {
                    TLRPC.MessageFwdHeader messageFwdHeader = message.fwd_from;
                    if (messageFwdHeader != null) {
                        B0 = fh3.n(messageFwdHeader.from_id);
                    } else {
                        B0 = s67.B0(s67Var.k);
                    }
                    TLRPC.Chat N0 = ye7.t1(i3).N0(Long.valueOf(-B0));
                    if (N0 != null) {
                        if (N0.left || N0.kicked) {
                            i2 |= 1;
                        }
                        TLRPC.MessageFwdHeader messageFwdHeader2 = message.fwd_from;
                        if (messageFwdHeader2 != null) {
                            i = messageFwdHeader2.date;
                        } else {
                            i = message.date;
                        }
                        if (i - N0.date < 86400) {
                            i2 |= 2;
                        }
                    }
                }
                ArrayList<String> arrayList = tL_messageMediaPoll.poll.countries_iso2;
                if (arrayList != null && !arrayList.isEmpty()) {
                    if (!tL_messageMediaPoll.poll.countries_iso2.contains(ye7.t1(i3).m4.Z.f)) {
                        return i2 | 4;
                    }
                    return i2;
                }
                return i2;
            }
        }
        return 0;
    }

    public static SpannableStringBuilder b(int i, s67 s67Var) {
        TLRPC.MessageMedia messageMedia;
        long B0;
        int i2;
        int i3;
        if (s67Var.D == 17) {
            TLRPC.Message message = s67Var.k;
            int i4 = s67Var.K1;
            TLRPC.MessageMedia n1 = s67.n1(message);
            if (TLRPC.TL_messageMediaPoll.class.isInstance(n1)) {
                messageMedia = (TLRPC.MessageMedia) TLRPC.TL_messageMediaPoll.class.cast(n1);
            } else {
                messageMedia = null;
            }
            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
            if (tL_messageMediaPoll != null) {
                if (nwd.a(i, 4)) {
                    ArrayList arrayList = new ArrayList(tL_messageMediaPoll.poll.countries_iso2.size());
                    ArrayList<String> arrayList2 = tL_messageMediaPoll.poll.countries_iso2;
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size) {
                        String str = arrayList2.get(i5);
                        i5++;
                        String str2 = str;
                        String i0 = nd6.i0(2131750449, str2);
                        if (!TextUtils.isEmpty(i0)) {
                            str2 = i0;
                        }
                        arrayList.add(str2);
                    }
                    boolean z = tL_messageMediaPoll.poll.subscribers_only;
                    if (arrayList.size() == 1) {
                        if (z) {
                            i3 = 2131746812;
                        } else {
                            i3 = 2131746809;
                        }
                        return hm.S2(nd6.a0(null, null, i3, arrayList.get(0)));
                    }
                    StringBuffer stringBuffer = new StringBuffer();
                    for (int i6 = 0; i6 < arrayList.size() - 1; i6++) {
                        if (stringBuffer.length() > 0) {
                            stringBuffer.append(", ");
                        }
                        stringBuffer.append((String) arrayList.get(i6));
                    }
                    if (z) {
                        i2 = 2131746811;
                    } else {
                        i2 = 2131746808;
                    }
                    return hm.S2(nd6.a0(null, null, i2, stringBuffer, b10.g(1, arrayList)));
                } else if (nwd.a(i, 1)) {
                    TLRPC.MessageFwdHeader messageFwdHeader = message.fwd_from;
                    if (messageFwdHeader != null) {
                        B0 = fh3.n(messageFwdHeader.from_id);
                    } else {
                        B0 = s67.B0(s67Var.k);
                    }
                    return hm.S2(nd6.a0(null, null, 2131746813, fh3.t(ye7.t1(i4).N0(Long.valueOf(-B0)))));
                } else if (nwd.a(i, 2)) {
                    return hm.S2(nd6.M0(2131746810, null));
                }
            }
        }
        return null;
    }
}

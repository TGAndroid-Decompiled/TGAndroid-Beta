package defpackage;

import android.text.style.ClickableSpan;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class yq0 implements vmc {
    public final byte a;

    public yq0(byte b) {
        this.a = b;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                return;
            case 1:
                ArrayList arrayList = (ArrayList) obj;
                vjc vjcVar = (vjc) obj2;
                ArrayList n = lfc.n();
                int size = n.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = n.get(i);
                    i++;
                    int i2 = qs0.b;
                    kic M = kic.M(qs0.class);
                    M.H = (dfc) obj3;
                    arrayList.add(M);
                }
                return;
            case 2:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                return;
            case 3:
                ClickableSpan clickableSpan = (ClickableSpan) obj;
                TextView textView = (TextView) obj2;
                return;
            default:
                Boolean bool2 = (Boolean) obj;
                HashSet<Long> hashSet = (HashSet) obj2;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.convertToConferenceCall(bool2.booleanValue(), hashSet);
                    return;
                }
                return;
        }
    }

    public yq0(Object obj, byte b) {
        this.a = b;
    }
}

package defpackage;

import android.app.Activity;
import android.webkit.WebView;
import android.widget.TextView;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_wallet_sendTransfer;
import org.telegram.ui.Wallet.WalletEngine2;
public final class y7b implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public y7b(WalletEngine2 walletEngine2, xpc xpcVar, TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer, String str, String str2) {
        this.a = (byte) 13;
        this.b = walletEngine2;
        this.c = xpcVar;
        this.e = tLMethod_wallet_sendTransfer;
        this.d = str;
        this.f = str2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y7b.run():void");
    }

    public y7b(ngb ngbVar, String str, TLRPC.TL_error tL_error, TLObject tLObject, TextView textView) {
        this.a = (byte) 5;
        this.b = ngbVar;
        this.d = str;
        this.c = tL_error;
        this.e = tLObject;
        this.f = textView;
    }

    public y7b(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public y7b(List list, vpc vpcVar, TLRPC.TL_inputStorePaymentStarsTopup tL_inputStorePaymentStarsTopup, TL_stars.TL_starsTopupOption tL_starsTopupOption, Activity activity) {
        this.a = (byte) 3;
        this.b = list;
        this.f = vpcVar;
        this.c = tL_inputStorePaymentStarsTopup;
        this.d = tL_starsTopupOption;
        this.e = activity;
    }

    public y7b(a9b a9bVar, TLRPC.TL_error tL_error, vpc vpcVar, TLObject tLObject, TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars) {
        this.a = (byte) 2;
        this.b = a9bVar;
        this.c = tL_error;
        this.f = vpcVar;
        this.d = tLObject;
        this.e = tL_inputInvoiceStars;
    }

    public y7b(WalletEngine2 walletEngine2, AtomicBoolean atomicBoolean, vpc vpcVar, TL_wallet.walletTransaction wallettransaction, String str) {
        this.a = (byte) 12;
        this.b = walletEngine2;
        this.c = atomicBoolean;
        this.f = vpcVar;
        this.e = wallettransaction;
        this.d = str;
    }

    public y7b(boolean[] zArr, WebView webView, y19 y19Var, String str, mv0 mv0Var) {
        this.a = (byte) 14;
        this.c = zArr;
        this.b = webView;
        this.e = y19Var;
        this.d = str;
        this.f = mv0Var;
    }
}

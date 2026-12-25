package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class ya7 implements kb7 {
    public final lb7 a;
    public final l57 b;
    public final int c;

    public ya7(lb7 lb7Var, l57 l57Var, int i) {
        this.a = lb7Var;
        this.b = l57Var;
        this.c = i;
    }

    @Override
    public final void a(s97 s97Var) {
        byte[] bArr;
        int i;
        l57 l57Var = this.b;
        if (TextUtils.isEmpty(l57Var.a)) {
            b2e.g("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        int i2 = pf6.a;
        String str = l57Var.a;
        r57 r57Var = new r57();
        u57 u57Var = new u57();
        List list = Collections.EMPTY_LIST;
        zv4 zv4Var = x06.b;
        zp9 zp9Var = zp9.e;
        w57 w57Var = new w57();
        z57 z57Var = z57.d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        z63 z63Var = new z63((byte) 22, false);
        z63Var.b = l57Var.r;
        z57 z57Var2 = new z57(z63Var);
        CharSequence charSequence = l57Var.b;
        j67 j67Var = new j67();
        j67Var.f = l57Var.c;
        j67Var.g = l57Var.d;
        j67Var.n = l57Var.h;
        Bundle bundle = null;
        j67Var.i = pf6.c(null);
        Bitmap bitmap = l57Var.e;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (l57Var.f == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                    l57Var.f = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                } catch (IOException e) {
                    b2e.h("MediaDescriptionCompat", "Failed to compress MediaDescriptionCompat artwork", e);
                }
            }
            bArr = l57Var.f;
        }
        if (bArr != null) {
            j67Var.b(bArr, 3);
        }
        Bundle bundle2 = l57Var.n;
        if (bundle2 != null) {
            bundle = new Bundle(bundle2);
        }
        boolean z = true;
        if (bundle != null && bundle.containsKey("android.media.extra.BT_FOLDER_TYPE")) {
            long j = bundle.getLong("android.media.extra.BT_FOLDER_TYPE");
            if (j != 0) {
                if (j == 1) {
                    i = 1;
                } else if (j == 2) {
                    i = 2;
                } else if (j == 3) {
                    i = 3;
                } else if (j == 4) {
                    i = 4;
                } else if (j == 5) {
                    i = 5;
                } else if (j == 6) {
                    i = 6;
                }
                j67Var.q = Integer.valueOf(i);
                bundle.remove("android.media.extra.BT_FOLDER_TYPE");
            }
            i = 0;
            j67Var.q = Integer.valueOf(i);
            bundle.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        j67Var.r = Boolean.FALSE;
        if (bundle != null && bundle.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            j67Var.I = Integer.valueOf((int) bundle.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null && bundle.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            j67Var.K = x06.q(x06.q(stringArrayList));
        }
        if (bundle != null && bundle.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            j67Var.a = bundle.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            j67Var.e = charSequence;
            bundle.remove("androidx.media3.mediadescriptioncompat.title");
        } else {
            j67Var.a = charSequence;
        }
        if (bundle != null && !bundle.isEmpty()) {
            j67Var.J = bundle;
        }
        j67Var.s = Boolean.TRUE;
        l67 l67Var = new l67(j67Var);
        if (u57Var.b != null && u57Var.a == null) {
            z = false;
        }
        tjf.q(z);
        d67 d67Var = new d67(str2, new s57(r57Var), null, new x57(w57Var), l67Var, z57Var2);
        lb7 lb7Var = this.a;
        bl6 k = lb7Var.j.k(s97Var, x06.u(d67Var));
        k.b(new d25(k, new lr(lb7Var, s97Var, this.c), (byte) 0), new bj2(lb7Var, (byte) 3));
    }
}

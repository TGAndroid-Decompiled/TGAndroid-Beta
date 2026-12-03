package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class z17 implements l27 {
    public final m27 a;
    public final jw6 b;
    public final int c;

    public z17(m27 m27Var, jw6 jw6Var, int i) {
        this.a = m27Var;
        this.b = jw6Var;
        this.c = i;
    }

    @Override
    public final void a(t07 t07Var) {
        byte[] bArr;
        jw6 jw6Var = this.b;
        if (TextUtils.isEmpty(jw6Var.a)) {
            amd.f("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        int i = j66.a;
        String str = jw6Var.a;
        pw6 pw6Var = new pw6();
        sw6 sw6Var = new sw6();
        List list = Collections.EMPTY_LIST;
        gs5 gs5Var = is5.b;
        se9 se9Var = se9.e;
        uw6 uw6Var = new uw6();
        xw6 xw6Var = xw6.d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        no3 no3Var = new no3((byte) 17, false);
        no3Var.b = jw6Var.r;
        xw6 xw6Var2 = new xw6(no3Var);
        CharSequence charSequence = jw6Var.b;
        hx6 hx6Var = new hx6();
        hx6Var.f = jw6Var.c;
        hx6Var.g = jw6Var.d;
        hx6Var.n = jw6Var.h;
        Bundle bundle = null;
        hx6Var.i = j66.c(null);
        Bitmap bitmap = jw6Var.e;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (jw6Var.f == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                    jw6Var.f = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                } catch (IOException e) {
                    amd.g("MediaDescriptionCompat", "Failed to compress MediaDescriptionCompat artwork", e);
                }
            }
            bArr = jw6Var.f;
        }
        int i2 = 3;
        if (bArr != null) {
            hx6Var.b(bArr, 3);
        }
        Bundle bundle2 = jw6Var.n;
        if (bundle2 != null) {
            bundle = new Bundle(bundle2);
        }
        boolean z = true;
        if (bundle != null && bundle.containsKey("android.media.extra.BT_FOLDER_TYPE")) {
            long j = bundle.getLong("android.media.extra.BT_FOLDER_TYPE");
            if (j != 0) {
                if (j == 1) {
                    i2 = 1;
                } else if (j == 2) {
                    i2 = 2;
                } else if (j != 3) {
                    if (j == 4) {
                        i2 = 4;
                    } else if (j == 5) {
                        i2 = 5;
                    } else if (j == 6) {
                        i2 = 6;
                    }
                }
                hx6Var.q = Integer.valueOf(i2);
                bundle.remove("android.media.extra.BT_FOLDER_TYPE");
            }
            i2 = 0;
            hx6Var.q = Integer.valueOf(i2);
            bundle.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        hx6Var.r = Boolean.FALSE;
        if (bundle != null && bundle.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            hx6Var.I = Integer.valueOf((int) bundle.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null && bundle.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            hx6Var.K = is5.q(is5.q(stringArrayList));
        }
        if (bundle != null && bundle.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            hx6Var.a = bundle.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            hx6Var.e = charSequence;
            bundle.remove("androidx.media3.mediadescriptioncompat.title");
        } else {
            hx6Var.a = charSequence;
        }
        if (bundle != null && !bundle.isEmpty()) {
            hx6Var.J = bundle;
        }
        hx6Var.s = Boolean.TRUE;
        jx6 jx6Var = new jx6(hx6Var);
        if (sw6Var.b != null && sw6Var.a == null) {
            z = false;
        }
        v2f.p(z);
        bx6 bx6Var = new bx6(str2, new qw6(pw6Var), null, new vw6(uw6Var), jx6Var, xw6Var2);
        m27 m27Var = this.a;
        ub6 k = m27Var.j.k(t07Var, is5.u(bx6Var));
        k.b(new ov4(k, new wp(m27Var, t07Var, this.c), (byte) 0), new fg2(m27Var, (byte) 4));
    }
}

package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import java.io.File;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.a;
import org.telegram.ui.web.HttpGetFileTask;
public final class x5d implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;

    public x5d(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                y5d y5dVar = (y5d) obj;
                EditText editText = y5dVar.a;
                TextView[] textViewArr = y5dVar.O;
                TextView textView = textViewArr[i];
                if (textView != null && !TextUtils.isEmpty(textView.getText())) {
                    String charSequence = textViewArr[i].getText().toString();
                    editText.setText(charSequence);
                    editText.setSelection(charSequence.length());
                    y5dVar.a();
                    y5dVar.a();
                    Runnable runnable = y5dVar.r;
                    if (runnable != null) {
                        editText.post(runnable);
                        return;
                    }
                    return;
                }
                return;
            default:
                skc skcVar = (skc) obj;
                int i2 = skcVar.b.i.q;
                if (i2 == 2) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    yi0.e().b(false);
                    skcVar.updateAppUpdateViews(i, true);
                    return;
                } else if (i2 == 3) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    yi0 e = yi0.e();
                    if (e.j) {
                        HttpGetFileTask httpGetFileTask = e.l;
                        if (httpGetFileTask != null) {
                            httpGetFileTask.cancel(false);
                        }
                        e.j = false;
                        sv7.e().k(299, new Object[0]);
                    }
                    skcVar.updateAppUpdateViews(i, true);
                    return;
                } else {
                    File g = a.a.g();
                    if (g != null) {
                        bm.v2(g, "Telegram.apk", "application/vnd.android.package-archive", skcVar.d, null, false);
                        return;
                    }
                    return;
                }
        }
    }
}

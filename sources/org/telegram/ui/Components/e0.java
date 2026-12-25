package org.telegram.ui.Components;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ThemeEditorView;
public final class e0 extends tn9 {
    public final Context c;
    public int d;
    public ArrayList e = new ArrayList();
    public ArrayList f = new ArrayList();
    public v79 h;
    public String n;
    public final ThemeEditorView.EditorAlert r;

    public e0(ThemeEditorView.EditorAlert editorAlert, Context context) {
        this.r = editorAlert;
        this.c = context;
    }

    public static CharSequence E(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String trim = str.trim();
        String lowerCase = trim.toLowerCase();
        int i = 0;
        while (true) {
            int indexOf = lowerCase.indexOf(str2, i);
            if (indexOf == -1) {
                break;
            }
            int length = str2.length() + indexOf;
            if (i != 0) {
                if (i != indexOf + 1) {
                    spannableStringBuilder.append((CharSequence) trim.substring(i, indexOf));
                }
            } else if (indexOf != 0) {
                spannableStringBuilder.append((CharSequence) trim.substring(0, indexOf));
            }
            String substring = trim.substring(indexOf, Math.min(trim.length(), length));
            if (substring.startsWith(" ")) {
                spannableStringBuilder.append((CharSequence) " ");
            }
            String trim2 = substring.trim();
            int length2 = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) trim2);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-11697229), length2, trim2.length() + length2, 33);
            i = length;
        }
        if (i != -1 && i < trim.length()) {
            spannableStringBuilder.append((CharSequence) trim.substring(i));
        }
        return spannableStringBuilder;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return true;
    }

    @Override
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        int c;
        if (vo9Var.f == 0) {
            boolean z = true;
            int i2 = i - 1;
            h8c h8cVar = (h8c) ((ArrayList) this.e.get(i2)).get(0);
            if (h8cVar.e == d7c.ye) {
                c = 0;
            } else {
                c = h8cVar.c();
            }
            d4c d4cVar = (d4c) vo9Var.a;
            d4cVar.a.setText((CharSequence) this.f.get(i2));
            d4cVar.b = c;
            if (c != 0) {
                z = false;
            }
            d4cVar.setWillNotDraw(z);
            d4cVar.invalidate();
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View d4cVar;
        Context context = this.c;
        if (i != 0) {
            d4cVar = new View(context);
            d4cVar.setLayoutParams(new ho9(-1, cn.M(56.0f)));
        } else {
            d4cVar = new d4c(context);
            d4cVar.setLayoutParams(new ho9(-1, -2));
        }
        return new vo9(d4cVar);
    }
}

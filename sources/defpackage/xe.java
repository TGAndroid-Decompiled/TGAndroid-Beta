package defpackage;

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class xe implements View.OnClickListener {
    public final byte a;
    public final ni2[] b;

    public xe(ni2[] ni2VarArr, byte b) {
        this.a = b;
        this.b = ni2VarArr;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ni2[] ni2VarArr = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) view.getTag();
                ni2VarArr[num.intValue()].c(!ni2VarArr[num.intValue()].b(), true);
                return;
            case 1:
                Integer num2 = (Integer) view.getTag();
                ni2VarArr[num2.intValue()].c(!ni2VarArr[num2.intValue()].b(), true);
                return;
            case 2:
                Integer num3 = (Integer) view.getTag();
                ni2VarArr[num3.intValue()].c(!ni2VarArr[num3.intValue()].b(), true);
                return;
            case 3:
                ni2 ni2Var = ni2VarArr[0];
                ni2Var.c(!ni2Var.b(), true);
                return;
            default:
                RectF rectF = ProfileActivity.s7;
                ni2 ni2Var2 = ni2VarArr[0];
                ni2Var2.c(!ni2Var2.b(), true);
                return;
        }
    }
}

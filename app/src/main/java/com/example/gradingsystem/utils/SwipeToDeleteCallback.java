package com.example.gradingsystem.utils;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;

public abstract class SwipeToDeleteCallback extends ItemTouchHelper.SimpleCallback {
    private final Paint paint = new Paint();
    private final Context ctx;
    public SwipeToDeleteCallback(Context ctx) { super(0, ItemTouchHelper.LEFT|ItemTouchHelper.RIGHT); this.ctx=ctx; }
    @Override public boolean onMove(@NonNull RecyclerView rv,@NonNull RecyclerView.ViewHolder vh,@NonNull RecyclerView.ViewHolder t){return false;}
    @Override
    public void onChildDraw(@NonNull Canvas c,@NonNull RecyclerView rv,@NonNull RecyclerView.ViewHolder vh,float dX,float dY,int action,boolean active){
        if(action==ItemTouchHelper.ACTION_STATE_SWIPE){
            android.view.View item=vh.itemView;float h=item.getBottom()-item.getTop();float sz=h/3f;
            paint.setColor(0xFFF87171);
            android.graphics.RectF bg;
            if(dX>0)bg=new android.graphics.RectF(item.getLeft(),item.getTop(),dX,item.getBottom());
            else bg=new android.graphics.RectF(item.getRight()+dX,item.getTop(),item.getRight(),item.getBottom());
            c.drawRect(bg,paint);
            Drawable icon=ContextCompat.getDrawable(ctx,android.R.drawable.ic_menu_delete);
            if(icon!=null){int mg=(int)((h-sz*2)/2);int top=item.getTop()+mg;int bot=top+(int)(sz*2);int left,right;
            if(dX>0){left=item.getLeft()+mg;right=left+(int)(sz*2);}else{right=item.getRight()-mg;left=right-(int)(sz*2);}
            icon.setBounds(left,top,right,bot);icon.setTint(0xFFFFFFFF);icon.draw(c);}
        }
        super.onChildDraw(c,rv,vh,dX,dY,action,active);
    }
}

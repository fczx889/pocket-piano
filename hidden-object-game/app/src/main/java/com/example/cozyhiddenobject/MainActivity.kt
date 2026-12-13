package com.example.cozyhiddenobject

import android.app.Activity
import android.os.Bundle
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Color
import android.view.MotionEvent
import android.view.View
import android.widget.Toast
import kotlin.math.min

class MainActivity : Activity() {
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState)
  window.statusBarColor = Color.rgb(90,60,45)
  window.navigationBarColor = Color.rgb(90,60,45)
  setContentView(GameView(this))
 }
}

private class GameView(activity: Activity) : View(activity) {
 private val p = Paint(3)
 private val names = listOf("热水瓶","泰迪熊","蓝眼镜","手提包","绿色吉他")
 private val found = mutableSetOf<Int>()
 private var level = 1
 private val colors = intArrayOf(0xffd25037.toInt(),0xff966441.toInt(),0xff3282cd.toInt(),0xffb44b78.toInt(),0xff419155.toInt())
 private fun box(c:Canvas,x:Float,y:Float,w:Float,h:Float,color:Int,r:Float=10f) {
  p.color=color; p.style=Paint.Style.FILL; c.drawRoundRect(x,y,x+w,y+h,r,r,p)
 }
 private fun label(c:Canvas,s:String,x:Float,y:Float,size:Float,color:Int=Color.DKGRAY) {
  p.color=color; p.textSize=size; p.typeface=android.graphics.Typeface.DEFAULT_BOLD; c.drawText(s,x,y,p)
 }
 override fun onDraw(c:Canvas) {
  val sc=min(width/400f,height/760f); c.save(); c.scale(sc,sc)
  c.drawColor(0xfffaebd2.toInt())
  box(c,0f,0f,400f,105f,0xff704b3a.toInt(),0f)
  label(c,"暖 屋 寻 物",105f,48f,27f,Color.WHITE)
  label(c,"第 "+level+" 关   找到 "+found.size+"/5",112f,82f,16f,0xffffe1b4.toInt())
  box(c,18f,125f,364f,540f,0xffeecfa5.toInt(),18f)
  box(c,38f,155f,120f,140f,0xff73b4cd.toInt())
  box(c,218f,185f,136f,20f,0xff825230.toInt(),4f)
  for(i in 0..4) box(c,230f+i*22f,145f,17f,40f,intArrayOf(0xffd56b55.toInt(),0xff719b77.toInt(),0xffe2b34f.toInt(),0xff6f86b4.toInt(),0xffbd7c9d.toInt())[i],2f)
  box(c,45f,385f,310f,145f,0xffbe7753.toInt(),28f)
  box(c,60f,365f,280f,90f,0xffd3976f.toInt(),24f)
  box(c,110f,555f,185f,20f,0xff855334.toInt())
  box(c,125f,575f,13f,60f,0xff855334.toInt())
  box(c,267f,575f,13f,60f,0xff855334.toInt())
  if(0 !in found) box(c,42f,430f,41f,90f,colors[0])
  if(1 !in found) { p.color=colors[1]; c.drawCircle(319f,420f,28f,p); c.drawCircle(300f,395f,12f,p); c.drawCircle(338f,395f,12f,p) }
  if(2 !in found) { p.color=colors[2]; p.style=Paint.Style.STROKE; p.strokeWidth=6f; c.drawCircle(115f,330f,15f,p); c.drawCircle(151f,330f,15f,p); c.drawLine(130f,330f,136f,330f,p); p.style=Paint.Style.FILL }
  if(3 !in found) box(c,300f,285f,55f,60f,colors[3])
  if(4 !in found) { p.color=colors[4]; c.drawOval(180f,485f,230f,555f,p); c.drawCircle(220f,510f,18f,p); p.strokeWidth=5f; p.color=Color.WHITE; c.drawLine(210f,500f,248f,445f,p) }
  box(c,18f,680f,364f,if(height/sc>740f) height/sc-692f else 65f,0xfffff8e8.toInt(),14f)
  label(c,"寻找这些物品：",34f,710f,17f)
  for(i in names.indices) label(c,(if(i in found) "✓ " else "○ ")+names[i],34f+(i%2)*180f,742f+(i/2)*27f,15f,if(i in found) 0xff378c50.toInt() else Color.DKGRAY)
  if(found.size==5) { box(c,75f,300f,250f,90f,0xfffff8dc.toInt(),18f); label(c,"太棒了！全部找到！",100f,350f,20f); label(c,"点击屏幕进入下一关",105f,378f,14f) }
  c.restore()
 }
 override fun onTouchEvent(e:MotionEvent):Boolean {
  if(e.action!=MotionEvent.ACTION_UP) return true
  val sc=min(width/400f,height/760f); val x=e.x/sc; val y=e.y/sc
  if(found.size==5) { level++; found.clear(); invalidate(); return true }
  val i=when {
   x<105f && y in 410f..540f -> 0
   x>285f && y in 375f..465f -> 1
   x in 95f..170f && y in 305f..355f -> 2
   x>285f && y in 265f..355f -> 3
   x in 165f..260f && y in 435f..570f -> 4
   else -> -1
  }
  if(i>=0 && found.add(i)) { Toast.makeText(context,"找到了："+names[i],Toast.LENGTH_SHORT).show(); invalidate() }
  return true
 }
}

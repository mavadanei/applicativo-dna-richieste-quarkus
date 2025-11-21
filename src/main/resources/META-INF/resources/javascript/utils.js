var lightDivMask;

/** dg:Rimuove il testo*/
function rimuovitesto(obj){		
	
	  var appo = document.getElementById(obj);
	  appo.value="";	
		
		
}
function disableModalWindow() {
	if (lightDivMask != null) {
		lightDivMask.hide();		
	}
}

function enableModalWindow() {
	if (lightDivMask == null) {
		lightDivMask=new modalWindow(); 
	}
	lightDivMask.show();
}

var modalWindow=function()  
{  
    this.divobj;  
    this.show=function()  
    {  
      if(!document.getElementById("xdivmasking1"))  
      {  
          var divEle=document.createElement('div');  
//          divEle.setAttribute("id","xdivmasking1");
          divEle.id = "xdivmasking1";
          document.body.appendChild(divEle);  
          var divSty=document.getElementById("xdivmasking1").style;  
          divSty.position="absolute"; divSty.top="0px"; divSty.left="0px";  
          divSty.zIndex="46"; divSty.opacity="0.01";divSty.backgroundColor="#000";  
          divSty.filter="alpha(opacity=1)";
  
          var divFram=document.createElement('iframe');  
          divFram.id = "xmaskframe1";
//          divFram.setAttribute("id","xmaskframe1");  
          document.body.appendChild(divFram);  
          divSty=document.getElementById("xmaskframe1").style;  
          divSty.position="absolute"; divSty.top="0px"; divSty.left="0px";   
          divSty.zIndex="45";divSty.border="none";divSty.filter="alpha(opacity=0)";  
       }  
  
       this.divobj=document.getElementById("xdivmasking1");  
       this.waitifrm=document.getElementById("xmaskframe1");  
         
       var dsh=document.documentElement.scrollHeight;  
       var dch=document.documentElement.clientHeight;  
       var dsw=document.documentElement.scrollWidth;  
       var dcw=document.documentElement.clientWidth;  
         
       var bdh=(dsh>dch)?dsh:dch;  
       var bdw=(dsw>dcw)?dsw:dcw;  
  
//       this.waitifrm.style.height=this.divobj.style.height=bdh+'px';  
//       this.waitifrm.style.width=this.divobj.style.width=bdw+'px';    
       this.waitifrm.style.display=this.divobj.style.display="block";  
    };  
    this.hide=function()  
    {  
        this.waitifrm.style.display=this.divobj.style.display="none";  
    };  
};
package controllers;

import java.io.IOException;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;

@ManagedBean
public class LoginController {

	private String usuario;

	private String password;

	public void ingresar() {
		System.out.println("Usuario : " + usuario);
		System.out.println("password : " + password);

		if (usuario.equals("admin") && password.equals("123456")) {
			// retorno mensaje al frontend (generada en el API
			// FacesContext.getCurrentInstance().addMessage("formLogin:txtUsuario",
			// new FacesMessage(FacesMessage.SEVERITY_INFO, "Usuario correcto", "Usuario
			// logueado exitosamente"));
			try {
				this.redireccionar("principal.xhtml");
			} catch (IOException ex) {
				FacesContext.getCurrentInstance().addMessage("formLogin:txtUsuario",
						new FacesMessage(FacesMessage.SEVERITY_FATAL, "La pagina no existe", ""));
				ex.printStackTrace();
			}

		} else {
			FacesContext.getCurrentInstance().addMessage("formLogin:txtUsuario",
					new FacesMessage(FacesMessage.SEVERITY_ERROR, "Usuario incorrecto", ""));
		}

	}

	private void redireccionar(String pagina) throws IOException {
		ExternalContext ec = FacesContext.getCurrentInstance().getExternalContext();
		ec.redirect(pagina);
	}

	public String getUsuario() {
		return usuario;
	}

	public String getPassword() {
		return password;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public void setPassword(String password) {
		this.password = password;
	}
}

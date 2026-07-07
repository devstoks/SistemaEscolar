// O objetivo deste script e trazer estatisticas dos usuarios para a pagina principal
	
$(document).ready(function() {
    $.ajax({
        url: 'SvStatistic',
        method: 'GET',
        dataType: 'json',
        success: function(data) {
            $('#totalAlunos').text(data.total || 0);
            $('#ativos').text(data.ativos || 0);
            $('#inativos').text(data.inativos || 0);

            if (data.inativos != 0) {
                $('#inativos').addClass("inativo-alerta");
            }
			
			if (data.ativos != 0) {
			    $('#ativos').addClass("ativo-alerta");
			}
        },
        error: function(error) {
            console.log("Erro AJAX:", error);

            $('#totalAlunos').text(42);
            $('#ativos').text(38);
            $('#inativos').text(4);
        }
    });
});